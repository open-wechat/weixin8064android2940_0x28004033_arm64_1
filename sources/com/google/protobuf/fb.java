package com.google.protobuf;

/* loaded from: classes14.dex */
public final class fb extends hb {
    @Override // com.google.protobuf.hb
    public void c(long j16, byte[] bArr, long j17, long j18) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.hb
    public boolean d(Object obj, long j16) {
        return ib.f26826i ? ib.i(obj, j16) != 0 : ib.j(obj, j16) != 0;
    }

    @Override // com.google.protobuf.hb
    public byte e(long j16) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.hb
    public byte f(Object obj, long j16) {
        return ib.f26826i ? ib.i(obj, j16) : ib.j(obj, j16);
    }

    @Override // com.google.protobuf.hb
    public double g(Object obj, long j16) {
        return Double.longBitsToDouble(j(obj, j16));
    }

    @Override // com.google.protobuf.hb
    public float h(Object obj, long j16) {
        return Float.intBitsToFloat(i(obj, j16));
    }

    @Override // com.google.protobuf.hb
    public void m(Object obj, long j16, boolean z16) {
        if (ib.f26826i) {
            ib.s(obj, j16, z16 ? (byte) 1 : (byte) 0);
        } else {
            ib.t(obj, j16, z16 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.protobuf.hb
    public void n(Object obj, long j16, byte b16) {
        if (ib.f26826i) {
            ib.s(obj, j16, b16);
        } else {
            ib.t(obj, j16, b16);
        }
    }

    @Override // com.google.protobuf.hb
    public void o(Object obj, long j16, double d16) {
        r(obj, j16, Double.doubleToLongBits(d16));
    }

    @Override // com.google.protobuf.hb
    public void p(Object obj, long j16, float f16) {
        q(obj, j16, Float.floatToIntBits(f16));
    }
}
