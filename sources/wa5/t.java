package wa5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public final class t {

    /* renamed from: b, reason: collision with root package name */
    public static final long f390264b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f390265c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f390266a;

    static {
        u.a(0.0f, 0.0f);
        f390264b = u.a(Float.NaN, Float.NaN);
    }

    public static final float a(long j16) {
        if (j16 != f390264b) {
            return Float.intBitsToFloat((int) (j16 & KeyboardMap.kValueMask));
        }
        throw new IllegalStateException("SizeCompat is unspecified".toString());
    }

    public static final float b(long j16) {
        if (j16 != f390264b) {
            return Float.intBitsToFloat((int) (j16 >> 32));
        }
        throw new IllegalStateException("SizeCompat is unspecified".toString());
    }

    public boolean equals(Object obj) {
        if (obj instanceof t) {
            return this.f390266a == ((t) obj).f390266a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f390266a);
    }

    public String toString() {
        long j16 = f390264b;
        long j17 = this.f390266a;
        if (!(j17 != j16)) {
            return "SizeCompat.Unspecified";
        }
        return "SizeCompat(" + b.e(b(j17), 1) + ", " + b.e(a(j17), 1) + ')';
    }
}
