package com.qq.taf.jce.dynamic;

/* loaded from: classes11.dex */
public class LongField extends NumberField {
    private long data;

    public LongField(long j16, int i16) {
        super(i16);
        this.data = j16;
    }

    public long get() {
        return this.data;
    }

    @Override // com.qq.taf.jce.dynamic.NumberField
    public Number getNumber() {
        return Long.valueOf(this.data);
    }

    public void set(long j16) {
        this.data = j16;
    }
}
