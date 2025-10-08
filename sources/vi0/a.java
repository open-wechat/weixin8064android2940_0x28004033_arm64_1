package vi0;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f381946a;

    /* renamed from: b, reason: collision with root package name */
    public final int f381947b;

    /* renamed from: c, reason: collision with root package name */
    public final int f381948c;

    public a(String id6, int i16, int i17) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f381946a = id6;
        this.f381947b = i16;
        this.f381948c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f381946a, aVar.f381946a) && this.f381947b == aVar.f381947b && this.f381948c == aVar.f381948c;
    }

    public int hashCode() {
        return (((this.f381946a.hashCode() * 31) + Integer.hashCode(this.f381947b)) * 31) + Integer.hashCode(this.f381948c);
    }

    public String toString() {
        return "Badge(id=" + this.f381946a + ", baselineVersion=" + this.f381947b + ", currentVersion=" + this.f381948c + ')';
    }
}
