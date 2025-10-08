package f4;

/* loaded from: classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final Object f225778a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f225779b;

    public d(Object obj, Object obj2) {
        this.f225778a = obj;
        this.f225779b = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f225778a, this.f225778a) && c.a(dVar.f225779b, this.f225779b);
    }

    public int hashCode() {
        Object obj = this.f225778a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f225779b;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    public String toString() {
        return "Pair{" + this.f225778a + " " + this.f225779b + "}";
    }
}
