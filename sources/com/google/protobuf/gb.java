package com.google.protobuf;

/* loaded from: classes14.dex */
public final class gb extends hb {
    @Override // com.google.protobuf.hb
    public void c(long j16, byte[] bArr, long j17, long j18) {
        this.f26788a.copyMemory((Object) null, j16, bArr, ib.f26824g + j17, j18);
    }

    @Override // com.google.protobuf.hb
    public boolean d(Object obj, long j16) {
        return this.f26788a.getBoolean(obj, j16);
    }

    @Override // com.google.protobuf.hb
    public byte e(long j16) {
        return this.f26788a.getByte(j16);
    }

    @Override // com.google.protobuf.hb
    public byte f(Object obj, long j16) {
        return this.f26788a.getByte(obj, j16);
    }

    @Override // com.google.protobuf.hb
    public double g(Object obj, long j16) {
        return this.f26788a.getDouble(obj, j16);
    }

    @Override // com.google.protobuf.hb
    public float h(Object obj, long j16) {
        return this.f26788a.getFloat(obj, j16);
    }

    @Override // com.google.protobuf.hb
    public void m(Object obj, long j16, boolean z16) {
        this.f26788a.putBoolean(obj, j16, z16);
    }

    @Override // com.google.protobuf.hb
    public void n(Object obj, long j16, byte b16) {
        this.f26788a.putByte(obj, j16, b16);
    }

    @Override // com.google.protobuf.hb
    public void o(Object obj, long j16, double d16) {
        this.f26788a.putDouble(obj, j16, d16);
    }

    @Override // com.google.protobuf.hb
    public void p(Object obj, long j16, float f16) {
        this.f26788a.putFloat(obj, j16, f16);
    }
}
