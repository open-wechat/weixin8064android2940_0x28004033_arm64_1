package cl2;

/* loaded from: classes2.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f24684a;

    /* renamed from: b, reason: collision with root package name */
    public final int f24685b;

    /* renamed from: c, reason: collision with root package name */
    public final int f24686c;

    public h0(float f16, int i16, int i17) {
        this.f24684a = f16;
        this.f24685b = i16;
        this.f24686c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Float.compare(this.f24684a, h0Var.f24684a) == 0 && this.f24685b == h0Var.f24685b && this.f24686c == h0Var.f24686c;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f24684a) * 31) + Integer.hashCode(this.f24685b)) * 31) + Integer.hashCode(this.f24686c);
    }

    public String toString() {
        return "MaxMediaHWInfo(ratioHW=" + this.f24684a + ", height=" + this.f24685b + ", width=" + this.f24686c + ')';
    }
}
