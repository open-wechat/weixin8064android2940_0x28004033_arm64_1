package wa5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    public static final long f390250b = m.a(0.0f, 0.0f);

    /* renamed from: c, reason: collision with root package name */
    public static final long f390251c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f390252d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f390253a;

    static {
        m.a(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
        f390251c = m.a(Float.NaN, Float.NaN);
    }

    public static final long a(long j16, float f16) {
        return m.a(b(j16) / f16, c(j16) / f16);
    }

    public static final float b(long j16) {
        if (j16 != f390251c) {
            return Float.intBitsToFloat((int) (j16 >> 32));
        }
        throw new IllegalStateException("OffsetCompat is unspecified".toString());
    }

    public static final float c(long j16) {
        if (j16 != f390251c) {
            return Float.intBitsToFloat((int) (j16 & KeyboardMap.kValueMask));
        }
        throw new IllegalStateException("OffsetCompat is unspecified".toString());
    }

    public static final long d(long j16, long j17) {
        return m.a(b(j16) - b(j17), c(j16) - c(j17));
    }

    public static final long e(long j16, long j17) {
        return m.a(b(j16) + b(j17), c(j16) + c(j17));
    }

    public static final long f(long j16, float f16) {
        return m.a(b(j16) * f16, c(j16) * f16);
    }

    public static String g(long j16) {
        if (!(j16 != f390251c)) {
            return "OffsetCompat.Unspecified";
        }
        return "OffsetCompat(" + b.e(b(j16), 1) + ", " + b.e(c(j16), 1) + ')';
    }

    public boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f390253a == ((l) obj).f390253a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f390253a);
    }

    public String toString() {
        return g(this.f390253a);
    }
}
