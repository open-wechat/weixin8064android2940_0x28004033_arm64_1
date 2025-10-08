package com.tencent.mapsdk.internal;

import java.io.UnsupportedEncodingException;

/* loaded from: classes4.dex */
public final class ms implements mu {

    /* renamed from: g, reason: collision with root package name */
    private int f31885g = 0;

    /* renamed from: h, reason: collision with root package name */
    private byte[] f31886h;

    private ms(byte[] bArr) {
        this.f31886h = bArr;
    }

    private void a(byte[] bArr) {
        this.f31886h = bArr;
        this.f31885g = 0;
    }

    private int b() {
        return this.f31885g;
    }

    private byte c() {
        int i16;
        byte[] bArr = this.f31886h;
        if (bArr == null || (i16 = this.f31885g) >= bArr.length) {
            return (byte) 0;
        }
        this.f31885g = i16 + 1;
        return bArr[i16];
    }

    private boolean d() {
        return c() != 0;
    }

    private int e() {
        return (int) e(2);
    }

    private char f() {
        long jC = 0;
        for (int i16 = 0; i16 < 2; i16++) {
            jC |= (c() & 255) << (i16 * 8);
        }
        return (char) jC;
    }

    private int g() {
        return (int) e(4);
    }

    private long h() {
        return e(8);
    }

    private String i() {
        int iE = (int) e(2);
        if (iE == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i16 = 0; i16 < iE; i16++) {
            stringBuffer.append(f());
        }
        return stringBuffer.toString();
    }

    private String j() {
        int iE = (int) e(2);
        if (iE == 0) {
            return "";
        }
        byte[] bArr = new byte[iE];
        for (int i16 = 0; i16 < iE; i16++) {
            bArr[i16] = c();
        }
        try {
            return new String(bArr, rv.f32703b);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    private boolean k() {
        return this.f31885g == this.f31886h.length - 1;
    }

    private void b(int i16) {
        this.f31885g -= i16;
    }

    private String d(int i16) {
        int i17 = i16 >> 1;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i18 = 0; i18 < i17; i18++) {
            stringBuffer.append(f());
        }
        return stringBuffer.toString();
    }

    private long e(int i16) {
        long jC = 0;
        for (int i17 = i16 - 1; i17 >= 0; i17--) {
            jC |= (c() & 255) << (i17 * 8);
        }
        return jC;
    }

    private byte[] a() {
        byte[] bArr = this.f31886h;
        int length = bArr.length;
        int i16 = this.f31885g;
        int i17 = length - i16;
        byte[] bArr2 = new byte[i17];
        System.arraycopy(bArr, i16, bArr2, 0, i17);
        return bArr2;
    }

    private byte[] c(int i16) {
        byte[] bArr = new byte[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            bArr[i17] = c();
        }
        return bArr;
    }

    private void a(int i16) {
        this.f31885g += i16;
    }
}
