package a2;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public final class y {

    /* renamed from: b */
    public static final long f769b = a0.c(4278190080L);

    /* renamed from: c */
    public static final long f770c = a0.c(4282664004L);

    /* renamed from: d */
    public static final long f771d = a0.c(4287137928L);

    /* renamed from: e */
    public static final long f772e = a0.c(4291611852L);

    /* renamed from: f */
    public static final long f773f = a0.c(KeyboardMap.kValueMask);

    /* renamed from: g */
    public static final long f774g = a0.c(4294901760L);

    /* renamed from: h */
    public static final long f775h;

    /* renamed from: i */
    public static final long f776i;

    /* renamed from: j */
    public static final long f777j;

    /* renamed from: k */
    public static final /* synthetic */ int f778k = 0;

    /* renamed from: a */
    public final long f779a;

    static {
        a0.c(4278255360L);
        f775h = a0.c(4278190335L);
        a0.c(4294967040L);
        a0.c(4278255615L);
        a0.c(4294902015L);
        f776i = a0.b(0);
        f777j = a0.a(0.0f, 0.0f, 0.0f, 0.0f, b2.h.f11175t);
    }

    public /* synthetic */ y(long j16) {
        this.f779a = j16;
    }

    public static final long a(long j16, b2.d colorSpace) {
        kotlin.jvm.internal.o.g(colorSpace, "colorSpace");
        if (kotlin.jvm.internal.o.b(colorSpace, f(j16))) {
            return j16;
        }
        b2.k kVarD = b2.e.d(f(j16), colorSpace, 0, 2, null);
        float[] fArrE = a0.e(j16);
        kVarD.a(fArrE);
        return a0.a(fArrE[0], fArrE[1], fArrE[2], fArrE[3], colorSpace);
    }

    public static long b(long j16, float f16, float f17, float f18, float f19, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = d(j16);
        }
        if ((i16 & 2) != 0) {
            f17 = h(j16);
        }
        if ((i16 & 4) != 0) {
            f18 = g(j16);
        }
        if ((i16 & 8) != 0) {
            f19 = e(j16);
        }
        return a0.a(f17, f18, f19, f16, f(j16));
    }

    public static final boolean c(long j16, long j17) {
        return j16 == j17;
    }

    public static final float d(long j16) {
        float fA;
        float f16;
        if ((63 & j16) == 0) {
            fA = (float) oh5.h0.a((j16 >>> 56) & 255);
            f16 = 255.0f;
        } else {
            fA = (float) oh5.h0.a((j16 >>> 6) & 1023);
            f16 = 1023.0f;
        }
        return fA / f16;
    }

    public static final float e(long j16) {
        return (63 & j16) == 0 ? ((float) oh5.h0.a((j16 >>> 32) & 255)) / 255.0f : c0.b((short) ((j16 >>> 16) & 65535));
    }

    public static final b2.d f(long j16) {
        b2.h hVar = b2.h.f11156a;
        return b2.h.f11177v[(int) (j16 & 63)];
    }

    public static final float g(long j16) {
        return (63 & j16) == 0 ? ((float) oh5.h0.a((j16 >>> 40) & 255)) / 255.0f : c0.b((short) ((j16 >>> 32) & 65535));
    }

    public static final float h(long j16) {
        return (63 & j16) == 0 ? ((float) oh5.h0.a((j16 >>> 48) & 255)) / 255.0f : c0.b((short) ((j16 >>> 48) & 65535));
    }

    public static String i(long j16) {
        return "Color(" + h(j16) + ", " + g(j16) + ", " + e(j16) + ", " + d(j16) + ", " + f(j16).f11151a + ')';
    }

    public boolean equals(Object obj) {
        if (obj instanceof y) {
            return this.f779a == ((y) obj).f779a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f779a);
    }

    public String toString() {
        return i(this.f779a);
    }
}
