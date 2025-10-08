package ce2;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f23184a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23185b;

    /* renamed from: c, reason: collision with root package name */
    public final int f23186c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f23187d;

    public b(String title, String desc, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        this.f23184a = title;
        this.f23185b = desc;
        this.f23186c = i16;
        this.f23187d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f23184a, bVar.f23184a) && kotlin.jvm.internal.o.b(this.f23185b, bVar.f23185b) && this.f23186c == bVar.f23186c && this.f23187d == bVar.f23187d;
    }

    public int hashCode() {
        return (((((this.f23184a.hashCode() * 31) + this.f23185b.hashCode()) * 31) + Integer.hashCode(this.f23186c)) * 31) + Boolean.hashCode(this.f23187d);
    }

    public String toString() {
        return "title:" + this.f23184a + "-:desc:" + this.f23185b + "-type:" + this.f23186c + "-choose:" + this.f23187d;
    }
}
