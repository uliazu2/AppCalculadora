package com.example.appcalculadora

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private var numero1: String = ""
    private var numero2: String = ""
    private var operacao: String = ""
    private var resultadoMostrado = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val tvResult = findViewById<TextView>(R.id.mostrarTexto)

        val onClickListener = View.OnClickListener { view ->
            if (resultadoMostrado) {
                tvResult.text = ""
                resultadoMostrado = false
            }

            when (view.id) {
                R.id.btn_um -> tvResult.append("1")
                R.id.btn_dois -> tvResult.append("2")
                R.id.btn_tres -> tvResult.append("3")
                R.id.btn_quatro -> tvResult.append("4")
                R.id.btn_cinco -> tvResult.append("5")
                R.id.btn_seis -> tvResult.append("6")
                R.id.btn_sete -> tvResult.append("7")
                R.id.btn_oito -> tvResult.append("8")
                R.id.btn_nove -> tvResult.append("9")
                R.id.btn_zero -> tvResult.append("0")
                R.id.btn_mais, R.id.btn_menos, R.id.btn_multi, R.id.btn_divisao -> {
                    if (tvResult.text.isNotEmpty()) {
                        numero1 = tvResult.text.toString()
                        when(view.id) {
                            R.id.btn_mais -> operacao = "+"
                            R.id.btn_menos -> operacao = "-"
                            R.id.btn_multi -> operacao = "*"
                            R.id.btn_divisao -> operacao = "/"
                        }
                        tvResult.text = ""
                    }
                }
            }
        }

        findViewById<Button>(R.id.btn_um).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_dois).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_tres).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_quatro).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_cinco).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_seis).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_sete).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_oito).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_nove).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_zero).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_mais).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_menos).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_divisao).setOnClickListener(onClickListener)
        findViewById<Button>(R.id.btn_multi).setOnClickListener(onClickListener)

        val btnCalcular = findViewById<Button>(R.id.btn__igual)

        btnCalcular.setOnClickListener {
            if (numero1.isNotEmpty() && tvResult.text.isNotEmpty() && operacao.isNotEmpty()) {
                numero2 = tvResult.text.toString()
                val n1 = numero1.toDouble()
                val n2 = numero2.toDouble()
                var resultado = 0.0

                when (operacao) {
                    "+" -> resultado = n1 + n2
                    "-" -> resultado = n1 - n2
                    "*" -> resultado = n1 * n2
                    "/" -> {
                        if (n2 != 0.0) {
                            resultado = n1 / n2
                        } else {
                            tvResult.text = "Erro"
                            resultadoMostrado = true
                            return@setOnClickListener
                        }
                    }
                }
                tvResult.text = resultado.toString()
                resultadoMostrado = true
                numero1 = ""
                numero2 = ""
                operacao = ""
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
