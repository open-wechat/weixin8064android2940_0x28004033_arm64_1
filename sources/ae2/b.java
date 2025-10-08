package ae2;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f2581a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2582b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2583c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2584d;

    public b(String id6, int i16, String url, String name) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(name, "name");
        this.f2581a = id6;
        this.f2582b = i16;
        this.f2583c = url;
        this.f2584d = name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f2581a, bVar.f2581a) && this.f2582b == bVar.f2582b && kotlin.jvm.internal.o.b(this.f2583c, bVar.f2583c) && kotlin.jvm.internal.o.b(this.f2584d, bVar.f2584d);
    }

    public int hashCode() {
        return (((((this.f2581a.hashCode() * 31) + Integer.hashCode(this.f2582b)) * 31) + this.f2583c.hashCode()) * 31) + this.f2584d.hashCode();
    }

    public String toString() {
        return "KTVReverbData(id=" + this.f2581a + ", reverbType=" + this.f2582b + ", url=" + this.f2583c + ", name=" + this.f2584d + ')';
    }
}
