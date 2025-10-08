package com.qq.taf.jce.dynamic;

/* loaded from: classes11.dex */
public class DoubleField extends NumberField {
    private double data;

    public DoubleField(double d16, int i16) {
        super(i16);
        this.data = d16;
    }

    public double get() {
        return this.data;
    }

    @Override // com.qq.taf.jce.dynamic.NumberField
    public Number getNumber() {
        return Double.valueOf(this.data);
    }

    public void set(double d16) {
        this.data = d16;
    }
}
