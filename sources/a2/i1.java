package a2;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public final class i1 {

    /* renamed from: b, reason: collision with root package name */
    public static final long f730b = (Float.floatToIntBits(0.5f) << 32) | (Float.floatToIntBits(0.5f) & KeyboardMap.kValueMask);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f731c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f732a;

    public static final float a(long j16) {
        return Float.intBitsToFloat((int) (j16 & KeyboardMap.kValueMask));
    }

    public boolean equals(Object obj) {
        if (obj instanceof i1) {
            return this.f732a == ((i1) obj).f732a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f732a);
    }

    public String toString() {
        return "TransformOrigin(packedValue=" + this.f732a + ')';
    }
}
