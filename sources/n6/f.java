package n6;

/* loaded from: classes12.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final k f309076a;

    /* renamed from: b, reason: collision with root package name */
    public final v6.j f309077b;

    /* renamed from: c, reason: collision with root package name */
    public final long f309078c;

    public f(k kVar, v6.j jVar, long j16, kotlin.jvm.internal.i iVar) {
        this.f309076a = kVar;
        this.f309077b = jVar;
        this.f309078c = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.o.b(this.f309076a, fVar.f309076a) && kotlin.jvm.internal.o.b(this.f309077b, fVar.f309077b) && z1.k.a(this.f309078c, fVar.f309078c);
    }

    public int hashCode() {
        int iHashCode = ((this.f309076a.hashCode() * 31) + this.f309077b.hashCode()) * 31;
        int i16 = z1.k.f441027d;
        return iHashCode + Long.hashCode(this.f309078c);
    }

    public String toString() {
        return "Snapshot(state=" + this.f309076a + ", request=" + this.f309077b + ", size=" + ((Object) z1.k.f(this.f309078c)) + ')';
    }
}
