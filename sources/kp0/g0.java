package kp0;

/* loaded from: classes5.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f293398a;

    /* renamed from: b, reason: collision with root package name */
    public final int f293399b;

    public g0(int i16, int i17) {
        this.f293398a = i16;
        this.f293399b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f293398a == g0Var.f293398a && this.f293399b == g0Var.f293399b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f293398a) * 31) + Integer.hashCode(this.f293399b);
    }

    public String toString() {
        return "TransitionSelectedPack(preIndex=" + this.f293398a + ", selectedIndex=" + this.f293399b + ')';
    }
}
