package com.example.a20_11;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText editCategory, editAmount;
    Button btnAdd;
    TextView textTotal;

    double total = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editCategory = findViewById(R.id.editCategory);
        editAmount = findViewById(R.id.editAmount);
        btnAdd = findViewById(R.id.btnAdd);
        textTotal = findViewById(R.id.textTotal);

        btnAdd.setOnClickListener(v -> {
            String category = editCategory.getText().toString().trim();
            String amountStr = editAmount.getText().toString().trim();

            if (category.isEmpty() || amountStr.isEmpty()) {
                textTotal.setText("Enter both category and amount.");
                return;
            }

            double amount = Double.parseDouble(amountStr);

            total += amount;

            textTotal.setText("Total: ₹" + total);

            // optional: clear inputs
            editCategory.setText("");
            editAmount.setText("");
        });
    }
}
