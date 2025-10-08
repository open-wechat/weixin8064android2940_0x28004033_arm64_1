package a2;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class a0 {
    /* JADX WARN: Removed duplicated region for block: B:87:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long a(float r10, float r11, float r12, float r13, b2.d r14) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.a0.a(float, float, float, float, b2.d):long");
    }

    public static final long b(int i16) {
        long j16 = i16 << 32;
        int i17 = y.f778k;
        return j16;
    }

    public static final long c(long j16) {
        long j17 = (j16 & KeyboardMap.kValueMask) << 32;
        int i16 = y.f778k;
        return j17;
    }

    public static final long d(long j16, long j17) {
        long jA = y.a(j16, y.f(j17));
        float fD = y.d(j17);
        float fD2 = y.d(jA);
        float f16 = 1.0f - fD2;
        float f17 = (fD * f16) + fD2;
        return a((f17 > 0.0f ? 1 : (f17 == 0.0f ? 0 : -1)) == 0 ? 0.0f : ((y.h(jA) * fD2) + ((y.h(j17) * fD) * f16)) / f17, (f17 > 0.0f ? 1 : (f17 == 0.0f ? 0 : -1)) == 0 ? 0.0f : ((y.g(jA) * fD2) + ((y.g(j17) * fD) * f16)) / f17, f17 == 0.0f ? 0.0f : ((y.e(jA) * fD2) + ((y.e(j17) * fD) * f16)) / f17, f17, y.f(j17));
    }

    public static final float[] e(long j16) {
        return new float[]{y.h(j16), y.g(j16), y.e(j16), y.d(j16)};
    }

    public static final long f(long j16, long j17, float f16) {
        b2.h hVar = b2.h.f11156a;
        b2.d dVar = b2.h.f11176u;
        long jA = y.a(j16, dVar);
        long jA2 = y.a(j17, dVar);
        float fD = y.d(jA);
        float fH = y.h(jA);
        float fG = y.g(jA);
        float fE = y.e(jA);
        float fD2 = y.d(jA2);
        float fH2 = y.h(jA2);
        float fG2 = y.g(jA2);
        float fE2 = y.e(jA2);
        return y.a(a(j3.a.a(fH, fH2, f16), j3.a.a(fG, fG2, f16), j3.a.a(fE, fE2, f16), j3.a.a(fD, fD2, f16), dVar), y.f(j17));
    }

    public static final float g(long j16) {
        b2.d dVarF = y.f(j16);
        long j17 = dVarF.f11152b;
        int i16 = b2.c.f11150e;
        if (!b2.c.a(j17, b2.c.f11146a)) {
            throw new IllegalArgumentException(("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) b2.c.b(dVarF.f11152b))).toString());
        }
        b2.w wVar = (b2.w) ((b2.y) dVarF).f11213n;
        float fDoubleValue = (float) ((((Number) wVar.invoke(Double.valueOf(y.h(j16)))).doubleValue() * 0.2126d) + (((Number) wVar.invoke(Double.valueOf(y.g(j16)))).doubleValue() * 0.7152d) + (((Number) wVar.invoke(Double.valueOf(y.e(j16)))).doubleValue() * 0.0722d));
        float f16 = 0.0f;
        if (fDoubleValue > 0.0f) {
            f16 = 1.0f;
            if (fDoubleValue < 1.0f) {
                return fDoubleValue;
            }
        }
        return f16;
    }

    public static final int h(long j16) {
        b2.d dVarF = y.f(j16);
        if (dVarF.d()) {
            return (int) (j16 >>> 32);
        }
        float[] fArrE = e(j16);
        b2.e.d(dVarF, null, 0, 3, null).a(fArrE);
        return ((int) ((fArrE[2] * 255.0f) + 0.5f)) | (((int) ((fArrE[3] * 255.0f) + 0.5f)) << 24) | (((int) ((fArrE[0] * 255.0f) + 0.5f)) << 16) | (((int) ((fArrE[1] * 255.0f) + 0.5f)) << 8);
    }
}
