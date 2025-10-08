package i3;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public final class t {

    /* renamed from: b */
    public static final v[] f266516b = {new v(0), new v(4294967296L), new v(8589934592L)};

    /* renamed from: c */
    public static final long f266517c = u.d(0, Float.NaN);

    /* renamed from: a */
    public final long f266518a;

    public /* synthetic */ t(long j16) {
        this.f266518a = j16;
    }

    public static final boolean a(long j16, long j17) {
        return j16 == j17;
    }

    public static final long b(long j16) {
        return f266516b[(int) ((j16 & 1095216660480L) >>> 32)].f266519a;
    }

    public static final float c(long j16) {
        return Float.intBitsToFloat((int) (j16 & KeyboardMap.kValueMask));
    }

    public static String d(long j16) {
        long jB = b(j16);
        if (v.a(jB, 0L)) {
            return "Unspecified";
        }
        if (v.a(jB, 4294967296L)) {
            return c(j16) + ".sp";
        }
        if (!v.a(jB, 8589934592L)) {
            return "Invalid";
        }
        return c(j16) + ".em";
    }

    public boolean equals(Object obj) {
        if (obj instanceof t) {
            return this.f266518a == ((t) obj).f266518a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f266518a);
    }

    public String toString() {
        return d(this.f266518a);
    }
}
