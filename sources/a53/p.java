package a53;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final q f1246a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1247b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1248c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f1249d;

    public p(q type, int i16, int i17, Integer num) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f1246a = type;
        this.f1247b = i16;
        this.f1248c = i17;
        this.f1249d = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f1246a == pVar.f1246a && this.f1247b == pVar.f1247b && this.f1248c == pVar.f1248c && kotlin.jvm.internal.o.b(this.f1249d, pVar.f1249d);
    }

    public int hashCode() {
        int iHashCode = ((((this.f1246a.hashCode() * 31) + Integer.hashCode(this.f1247b)) * 31) + Integer.hashCode(this.f1248c)) * 31;
        Integer num = this.f1249d;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "MenuItemConfig(type=" + this.f1246a + ", textRes=" + this.f1247b + ", iconRes=" + this.f1248c + ", iconColorRes=" + this.f1249d + ')';
    }
}
