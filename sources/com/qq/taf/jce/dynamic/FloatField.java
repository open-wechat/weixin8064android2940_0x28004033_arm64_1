package com.qq.taf.jce.dynamic;

/* loaded from: classes11.dex */
public class FloatField extends NumberField {
    private float data;

    public FloatField(float f16, int i16) {
        super(i16);
        this.data = f16;
    }

    public float get() {
        return this.data;
    }

    @Override // com.qq.taf.jce.dynamic.NumberField
    public Number getNumber() {
        return Float.valueOf(this.data);
    }

    public void set(float f16) {
        this.data = f16;
    }
}
