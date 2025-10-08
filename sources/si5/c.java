package si5;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final sj5.b f356672a;

    /* renamed from: b, reason: collision with root package name */
    public final sj5.b f356673b;

    /* renamed from: c, reason: collision with root package name */
    public final sj5.b f356674c;

    public c(sj5.b javaClass, sj5.b kotlinReadOnly, sj5.b kotlinMutable) {
        kotlin.jvm.internal.o.g(javaClass, "javaClass");
        kotlin.jvm.internal.o.g(kotlinReadOnly, "kotlinReadOnly");
        kotlin.jvm.internal.o.g(kotlinMutable, "kotlinMutable");
        this.f356672a = javaClass;
        this.f356673b = kotlinReadOnly;
        this.f356674c = kotlinMutable;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f356672a, cVar.f356672a) && kotlin.jvm.internal.o.b(this.f356673b, cVar.f356673b) && kotlin.jvm.internal.o.b(this.f356674c, cVar.f356674c);
    }

    public int hashCode() {
        return (((this.f356672a.hashCode() * 31) + this.f356673b.hashCode()) * 31) + this.f356674c.hashCode();
    }

    public String toString() {
        return "PlatformMutabilityMapping(javaClass=" + this.f356672a + ", kotlinReadOnly=" + this.f356673b + ", kotlinMutable=" + this.f356674c + ')';
    }
}
