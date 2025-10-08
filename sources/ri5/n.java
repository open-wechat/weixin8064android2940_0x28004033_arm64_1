package ri5;

/* loaded from: classes5.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final m f346433a;

    /* renamed from: b, reason: collision with root package name */
    public final int f346434b;

    public n(m kind, int i16) {
        kotlin.jvm.internal.o.g(kind, "kind");
        this.f346433a = kind;
        this.f346434b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.o.b(this.f346433a, nVar.f346433a) && this.f346434b == nVar.f346434b;
    }

    public int hashCode() {
        return (this.f346433a.hashCode() * 31) + Integer.hashCode(this.f346434b);
    }

    public String toString() {
        return "KindWithArity(kind=" + this.f346433a + ", arity=" + this.f346434b + ')';
    }
}
