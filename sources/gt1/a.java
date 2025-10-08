package gt1;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final double f255718a;

    /* renamed from: b, reason: collision with root package name */
    public final double f255719b;

    public a(double d16, double d17) {
        this.f255718a = d16;
        this.f255719b = d17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Double.compare(this.f255718a, aVar.f255718a) == 0 && Double.compare(this.f255719b, aVar.f255719b) == 0;
    }

    public int hashCode() {
        return (Double.hashCode(this.f255718a) * 31) + Double.hashCode(this.f255719b);
    }

    public String toString() {
        return "EcsKFDynamicCardViewInfo(offsetHeight=" + this.f255718a + ", offsetTop=" + this.f255719b + ')';
    }
}
