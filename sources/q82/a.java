package q82;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f333625a;

    /* renamed from: b, reason: collision with root package name */
    public final String f333626b;

    public a(int i16, String path) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f333625a = i16;
        this.f333626b = path;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f333625a == aVar.f333625a && kotlin.jvm.internal.o.b(this.f333626b, aVar.f333626b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f333625a) * 31) + this.f333626b.hashCode();
    }

    public String toString() {
        return "BGMData(id=" + this.f333625a + ", path=" + this.f333626b + ')';
    }
}
