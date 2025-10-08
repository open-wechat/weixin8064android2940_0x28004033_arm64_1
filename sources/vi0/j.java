package vi0;

/* loaded from: classes5.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f382037a;

    /* renamed from: b, reason: collision with root package name */
    public final String f382038b;

    /* renamed from: c, reason: collision with root package name */
    public final int f382039c;

    public j(String id6, String displayName, int i16) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(displayName, "displayName");
        this.f382037a = id6;
        this.f382038b = displayName;
        this.f382039c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.o.b(this.f382037a, jVar.f382037a) && kotlin.jvm.internal.o.b(this.f382038b, jVar.f382038b) && this.f382039c == jVar.f382039c;
    }

    public int hashCode() {
        return (((this.f382037a.hashCode() * 31) + this.f382038b.hashCode()) * 31) + Integer.hashCode(this.f382039c);
    }

    public String toString() {
        return "BeautyOptionGroup(id=" + this.f382037a + ", displayName=" + this.f382038b + ", order=" + this.f382039c + ')';
    }
}
