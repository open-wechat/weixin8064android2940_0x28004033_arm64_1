package ji5;

/* loaded from: classes6.dex */
public final class d implements f {

    /* renamed from: d, reason: collision with root package name */
    public final double f280338d;

    /* renamed from: e, reason: collision with root package name */
    public final double f280339e;

    public d(double d16, double d17) {
        this.f280338d = d16;
        this.f280339e = d17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ji5.f
    public boolean d(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).doubleValue() <= ((Number) comparable2).doubleValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ji5.h
    public boolean e(Comparable comparable) {
        double dDoubleValue = ((Number) comparable).doubleValue();
        return dDoubleValue >= this.f280338d && dDoubleValue <= this.f280339e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (!isEmpty() || !((d) obj).isEmpty()) {
            d dVar = (d) obj;
            if (!(this.f280338d == dVar.f280338d)) {
                return false;
            }
            if (!(this.f280339e == dVar.f280339e)) {
                return false;
            }
        }
        return true;
    }

    @Override // ji5.h
    public Comparable g() {
        return Double.valueOf(this.f280339e);
    }

    @Override // ji5.h
    public Comparable h() {
        return Double.valueOf(this.f280338d);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Double.hashCode(this.f280338d) * 31) + Double.hashCode(this.f280339e);
    }

    @Override // ji5.h
    public boolean isEmpty() {
        return this.f280338d > this.f280339e;
    }

    public String toString() {
        return this.f280338d + ".." + this.f280339e;
    }
}
