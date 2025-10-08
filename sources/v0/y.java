package v0;

/* loaded from: classes6.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public double f377651a;

    /* renamed from: b, reason: collision with root package name */
    public double f377652b;

    public y(double d16, double d17) {
        this.f377651a = d16;
        this.f377652b = d17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.o.b(Double.valueOf(this.f377651a), Double.valueOf(yVar.f377651a)) && kotlin.jvm.internal.o.b(Double.valueOf(this.f377652b), Double.valueOf(yVar.f377652b));
    }

    public int hashCode() {
        return (Double.hashCode(this.f377651a) * 31) + Double.hashCode(this.f377652b);
    }

    public String toString() {
        return "ComplexDouble(_real=" + this.f377651a + ", _imaginary=" + this.f377652b + ')';
    }
}
