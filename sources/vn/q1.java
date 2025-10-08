package vn;

/* loaded from: classes3.dex */
public final class q1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f384902a;

    /* renamed from: b, reason: collision with root package name */
    public final int f384903b;

    public q1(int i16, int i17) {
        this.f384902a = i16;
        this.f384903b = i17;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return this.f384902a == q1Var.f384902a && this.f384903b == q1Var.f384903b;
    }

    public int hashCode() {
        int i16 = this.f384902a;
        return ((i16 >>> 16) | (i16 << 16)) ^ this.f384903b;
    }

    public String toString() {
        return this.f384902a + "x" + this.f384903b;
    }
}
