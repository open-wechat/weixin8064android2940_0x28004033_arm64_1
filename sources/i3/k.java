package i3;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final long f266501b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f266502c = i.b(Float.NaN, Float.NaN);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f266503d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f266504a;

    static {
        float f16 = 0;
        f266501b = i.b(f16, f16);
    }

    public static final float a(long j16) {
        if (j16 != f266502c) {
            return Float.intBitsToFloat((int) (j16 & KeyboardMap.kValueMask));
        }
        throw new IllegalStateException("DpSize is unspecified".toString());
    }

    public static final float b(long j16) {
        if (j16 != f266502c) {
            return Float.intBitsToFloat((int) (j16 >> 32));
        }
        throw new IllegalStateException("DpSize is unspecified".toString());
    }

    public static String c(long j16) {
        if (!(j16 != f266502c)) {
            return "DpSize.Unspecified";
        }
        return ((Object) h.b(b(j16))) + " x " + ((Object) h.b(a(j16)));
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f266504a == ((k) obj).f266504a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f266504a);
    }

    public String toString() {
        return c(this.f266504a);
    }
}
