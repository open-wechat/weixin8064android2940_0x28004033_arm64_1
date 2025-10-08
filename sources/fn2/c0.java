package fn2;

/* loaded from: classes5.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f231984a;

    /* renamed from: b, reason: collision with root package name */
    public final int f231985b;

    /* renamed from: c, reason: collision with root package name */
    public final int f231986c;

    /* renamed from: d, reason: collision with root package name */
    public final int f231987d;

    public c0(int i16, int i17, int i18, int i19) {
        this.f231984a = i16;
        this.f231985b = i17;
        this.f231986c = i18;
        this.f231987d = i19;
    }

    public final int a() {
        return this.f231987d;
    }

    public final int b() {
        return this.f231985b;
    }

    public final int c() {
        return this.f231986c;
    }

    public final int d() {
        return this.f231984a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f231984a == c0Var.f231984a && this.f231985b == c0Var.f231985b && this.f231986c == c0Var.f231986c && this.f231987d == c0Var.f231987d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f231984a) * 31) + Integer.hashCode(this.f231985b)) * 31) + Integer.hashCode(this.f231986c)) * 31) + Integer.hashCode(this.f231987d);
    }

    public String toString() {
        return "RangeCounts(zeroToX=" + this.f231984a + ", xToY=" + this.f231985b + ", yToZ=" + this.f231986c + ", greaterOrEqualToZ=" + this.f231987d + ')';
    }
}
