package hi5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class e {

    /* renamed from: d */
    public static final d f262034d = new d(null);

    /* renamed from: e */
    public static final e f262035e;

    static {
        Integer num = zh5.a.f444936a;
        f262035e = num == null || num.intValue() >= 34 ? new ii5.a() : new c();
    }

    public abstract int a(int i16);

    public float b() {
        return a(24) / 1.6777216E7f;
    }

    public abstract int c();

    public int d(int i16) {
        return e(0, i16);
    }

    public int e(int i16, int i17) {
        int iC;
        int i18;
        int iA;
        int iC2;
        if (!(i17 > i16)) {
            throw new IllegalArgumentException(f.b(Integer.valueOf(i16), Integer.valueOf(i17)).toString());
        }
        int i19 = i17 - i16;
        if (i19 <= 0 && i19 != Integer.MIN_VALUE) {
            do {
                iC2 = c();
            } while (!(i16 <= iC2 && iC2 < i17));
            return iC2;
        }
        if (((-i19) & i19) == i19) {
            iA = a(31 - Integer.numberOfLeadingZeros(i19));
        } else {
            do {
                iC = c() >>> 1;
                i18 = iC % i19;
            } while ((iC - i18) + (i19 - 1) < 0);
            iA = i18;
        }
        return i16 + iA;
    }

    public long f() {
        return (c() << 32) + c();
    }

    public long g(long j16) {
        return h(0L, j16);
    }

    public long h(long j16, long j17) {
        long jF;
        long jF2;
        long j18;
        long jA;
        int iC;
        if (!(j17 > j16)) {
            throw new IllegalArgumentException(f.b(Long.valueOf(j16), Long.valueOf(j17)).toString());
        }
        long j19 = j17 - j16;
        if (j19 <= 0) {
            do {
                jF = f();
            } while (!(j16 <= jF && jF < j17));
            return jF;
        }
        if (((-j19) & j19) == j19) {
            int i16 = (int) j19;
            int i17 = (int) (j19 >>> 32);
            if (i16 != 0) {
                iC = a(31 - Integer.numberOfLeadingZeros(i16));
            } else if (i17 == 1) {
                iC = c();
            } else {
                jA = (a(31 - Integer.numberOfLeadingZeros(i17)) << 32) + (c() & KeyboardMap.kValueMask);
            }
            jA = iC & KeyboardMap.kValueMask;
        } else {
            do {
                jF2 = f() >>> 1;
                j18 = jF2 % j19;
            } while ((jF2 - j18) + (j19 - 1) < 0);
            jA = j18;
        }
        return j16 + jA;
    }
}
