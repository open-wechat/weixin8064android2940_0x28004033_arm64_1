package ie1;

/* loaded from: classes11.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final double f269491a;

    /* renamed from: b, reason: collision with root package name */
    public final double f269492b;

    public g(double d16, double d17) {
        this.f269491a = d16;
        this.f269492b = d17;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f269491a == gVar.f269491a && this.f269492b == gVar.f269492b;
    }

    public String toString() {
        return "Point{x=" + this.f269491a + ", y=" + this.f269492b + '}';
    }
}
