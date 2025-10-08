package com.qq.taf.jce.dynamic;

/* loaded from: classes11.dex */
public final class ByteField extends NumberField {
    private byte data;

    public ByteField(byte b16, int i16) {
        super(i16);
        this.data = b16;
    }

    public byte get() {
        return this.data;
    }

    @Override // com.qq.taf.jce.dynamic.NumberField
    public Number getNumber() {
        return Byte.valueOf(this.data);
    }

    public void set(byte b16) {
        this.data = b16;
    }
}
