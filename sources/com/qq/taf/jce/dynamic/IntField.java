package com.qq.taf.jce.dynamic;

/* loaded from: classes11.dex */
public class IntField extends NumberField {
    private int data;

    public IntField(int i16, int i17) {
        super(i17);
        this.data = i16;
    }

    public int get() {
        return this.data;
    }

    @Override // com.qq.taf.jce.dynamic.NumberField
    public Number getNumber() {
        return Integer.valueOf(this.data);
    }

    public void set(int i16) {
        this.data = i16;
    }
}
