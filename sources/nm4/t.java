package nm4;

/* loaded from: classes7.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final double f312799a;

    /* renamed from: b, reason: collision with root package name */
    public final double f312800b;

    public t(double d16, double d17) {
        this.f312799a = d16;
        this.f312800b = d17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Double.compare(this.f312799a, tVar.f312799a) == 0 && Double.compare(this.f312800b, tVar.f312800b) == 0;
    }

    public int hashCode() {
        return (Double.hashCode(this.f312799a) * 31) + Double.hashCode(this.f312800b);
    }

    public String toString() {
        return "WxGameCardViewInfo(offsetHeight=" + this.f312799a + ", offsetTop=" + this.f312800b + ')';
    }
}
