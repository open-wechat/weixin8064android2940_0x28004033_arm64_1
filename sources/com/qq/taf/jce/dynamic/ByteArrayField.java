package com.qq.taf.jce.dynamic;

/* loaded from: classes11.dex */
public class ByteArrayField extends JceField {
    private byte[] data;

    public ByteArrayField(byte[] bArr, int i16) {
        super(i16);
        this.data = bArr;
    }

    public byte[] get() {
        return this.data;
    }

    public void set(byte[] bArr) {
        this.data = bArr;
    }
}
