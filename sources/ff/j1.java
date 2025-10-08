package ff;

/* loaded from: classes10.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final double f228549a;

    /* renamed from: b, reason: collision with root package name */
    public final double f228550b;

    /* renamed from: c, reason: collision with root package name */
    public final double f228551c;

    /* renamed from: d, reason: collision with root package name */
    public final double f228552d;

    public j1(double d16, double d17, double d18, double d19) {
        this.f228549a = d16;
        this.f228550b = d17;
        this.f228551c = d18;
        this.f228552d = d19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return Double.compare(this.f228549a, j1Var.f228549a) == 0 && Double.compare(this.f228550b, j1Var.f228550b) == 0 && Double.compare(this.f228551c, j1Var.f228551c) == 0 && Double.compare(this.f228552d, j1Var.f228552d) == 0;
    }

    public int hashCode() {
        return (((((Double.hashCode(this.f228549a) * 31) + Double.hashCode(this.f228550b)) * 31) + Double.hashCode(this.f228551c)) * 31) + Double.hashCode(this.f228552d);
    }

    public String toString() {
        return "Position(x1=" + this.f228549a + ", y1=" + this.f228550b + ", x2=" + this.f228551c + ", y2=" + this.f228552d + ')';
    }
}
