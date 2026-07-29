package com.example.carroflex;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText txtEtanol,txtGasolina,txtMelhorOpção;
    Button btnConsultar;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtEtanol=findViewById(R.id.txtEtanol);
        txtGasolina=findViewById(R.id.txtGasilona);
        btnConsultar=findViewById(R.id.btnConsultar);
        txtMelhorOpção=findViewById(R.id.txtMelhorOpção);

        btnConsultar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double E = Double.parseDouble(txtEtanol.getText().toString());
                double G = Double.parseDouble(txtGasolina.getText().toString());
                double Media = (E/G) ;

                if(Media<0.7){
                    txtMelhorOpção.setText("A melhor opção e o Etanol");
                }
                else {
                    txtMelhorOpção.setText("A melhor opção e a Gasolina");
                }
            }
        });
    }
}