package com.iescastelar.tests;

import com.iescastelar.Calculadora;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTests{

	final Calculadora calculadora = new Calculadora();

	@Test
	void sumarDosNumerosPositivos(){
		assertEquals(5, calculadora.sumar(2, 3));
	}

	@Test
	void restarDosNumeros(){
		assertEquals(1, calculadora.restar(3, 2));
	}

	@Test
	void esPar(){
		assertTrue(calculadora.esPar(4));
		assertFalse(calculadora.esPar(5));
	}
}
