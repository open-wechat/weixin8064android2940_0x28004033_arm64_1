package wa5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public final class q {

    /* renamed from: b */
    public static final p f390259b = new p(null);

    /* renamed from: c */
    public static final long f390260c = s.a(Float.NaN, Float.NaN);

    /* renamed from: a */
    public final long f390261a;

    public /* synthetic */ q(long j16) {
        this.f390261a = j16;
    }

    public static final boolean a(long j16, long j17) {
        return j16 == j17;
    }

    public static final float b(long j16) {
        if (j16 != f390260c) {
            return Float.intBitsToFloat((int) (j16 >> 32));
        }
        throw new IllegalStateException("ScaleFactorCompat is unspecified".toString());
    }

    public static final float c(long j16) {
        if (j16 != f390260c) {
            return Float.intBitsToFloat((int) (j16 & KeyboardMap.kValueMask));
        }
        throw new IllegalStateException("ScaleFactorCompat is unspecified".toString());
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f390261a == ((q) obj).f390261a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f390261a);
    }

    public String toString() {
        long j16 = this.f390261a;
        if (!(j16 != f390260c)) {
            return "ScaleFactorCompat.Unspecified";
        }
        StringBuilder sb6 = new StringBuilder("ScaleFactorCompat(");
        float f16 = 10;
        float fB = b(j16) * f16;
        int i16 = (int) fB;
        if (fB - i16 >= 0.5f) {
            i16++;
        }
        sb6.append(i16 / f16);
        sb6.append(", ");
        float fC = c(j16) * f16;
        int i17 = (int) fC;
        if (fC - i17 >= 0.5f) {
            i17++;
        }
        sb6.append(i17 / f16);
        sb6.append(')');
        return sb6.toString();
    }
}
