package n6;

/* loaded from: classes12.dex */
public final class h extends k {

    /* renamed from: a, reason: collision with root package name */
    public final d2.c f309080a;

    /* renamed from: b, reason: collision with root package name */
    public final v6.f f309081b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(d2.c cVar, v6.f result) {
        super(null);
        kotlin.jvm.internal.o.g(result, "result");
        this.f309080a = cVar;
        this.f309081b = result;
    }

    @Override // n6.k
    public d2.c a() {
        return this.f309080a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f309080a, hVar.f309080a) && kotlin.jvm.internal.o.b(this.f309081b, hVar.f309081b);
    }

    public int hashCode() {
        d2.c cVar = this.f309080a;
        return ((cVar == null ? 0 : cVar.hashCode()) * 31) + this.f309081b.hashCode();
    }

    public String toString() {
        return "Error(painter=" + this.f309080a + ", result=" + this.f309081b + ')';
    }
}
