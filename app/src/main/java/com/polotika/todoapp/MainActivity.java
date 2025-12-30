package com.polotika.todoapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editBudget, editExpense;
    private TextView textResult;
    private AppCompatButton btnCopy, btnShare;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editBudget = findViewById(R.id.editBudget);
        editExpense = findViewById(R.id.editExpense);
        textResult = findViewById(R.id.textBudgetResult);
        btnCopy = findViewById(R.id.btnCopyBudget);
        btnShare = findViewById(R.id.btnShareBudget);

        findViewById(R.id.btnCalculateBudget).setOnClickListener(v -> calculateBudget());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        findViewById(R.id.btnResetBudget).setOnClickListener(v -> reset());
    }

    private void calculateBudget() {
        String budgetStr = editBudget.getText().toString().trim();
        String expenseStr = editExpense.getText().toString().trim();

        if (budgetStr.isEmpty() || expenseStr.isEmpty()) {
            Toast.makeText(this, "Enter all values", Toast.LENGTH_SHORT).show();
            return;
        }

        double budget = Double.parseDouble(budgetStr);
        double expense = Double.parseDouble(expenseStr);

        if (budget <= 0 || expense < 0) {
            Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
            return;
        }

        double usedAmount = Math.min(expense, budget);
        double remainingAmount = Math.max(0, budget - expense);
        double usagePercent = (usedAmount / budget) * 100;

        DecimalFormat df = new DecimalFormat("#.##");

        resultText =
                "Used amount: " + df.format(usedAmount) + "\n" +
                        "Remaining amount: " + df.format(remainingAmount) + "\n" +
                        "Usage %: " + df.format(usagePercent) + "%";

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(
                ClipData.newPlainText("BudgetUsage", resultText));
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(intent, "Share Result"));
    }

    private void reset() {
        editBudget.setText("");
        editExpense.setText("");
        textResult.setText("Budget result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        resultText = "";
    }
}
