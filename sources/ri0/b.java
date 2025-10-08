package ri0;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f346116a;

    /* renamed from: b, reason: collision with root package name */
    public String f346117b;

    /* renamed from: c, reason: collision with root package name */
    public int f346118c;

    public b(String filterKey, String str, int i16) {
        kotlin.jvm.internal.o.g(filterKey, "filterKey");
        this.f346116a = filterKey;
        this.f346117b = str;
        this.f346118c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f346116a, bVar.f346116a) && kotlin.jvm.internal.o.b(this.f346117b, bVar.f346117b) && this.f346118c == bVar.f346118c;
    }

    public int hashCode() {
        int iHashCode = this.f346116a.hashCode() * 31;
        String str = this.f346117b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f346118c);
    }

    public String toString() {
        return "FilterConfig(filterKey=" + this.f346116a + ", filterPath=" + this.f346117b + ", filterValue=" + this.f346118c + ')';
    }
}
