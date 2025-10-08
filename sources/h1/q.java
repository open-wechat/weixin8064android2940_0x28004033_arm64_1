package h1;

/* loaded from: classes12.dex */
public final class q implements a {

    /* renamed from: a, reason: collision with root package name */
    public final long f257645a;

    /* renamed from: b, reason: collision with root package name */
    public final long f257646b;

    /* renamed from: c, reason: collision with root package name */
    public final long f257647c;

    /* renamed from: d, reason: collision with root package name */
    public final long f257648d;

    public q(long j16, long j17, long j18, long j19, kotlin.jvm.internal.i iVar) {
        this.f257645a = j16;
        this.f257646b = j17;
        this.f257647c = j18;
        this.f257648d = j19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.o.b(kotlin.jvm.internal.i0.a(q.class), kotlin.jvm.internal.i0.a(obj.getClass()))) {
            return false;
        }
        q qVar = (q) obj;
        return a2.y.c(this.f257645a, qVar.f257645a) && a2.y.c(this.f257646b, qVar.f257646b) && a2.y.c(this.f257647c, qVar.f257647c) && a2.y.c(this.f257648d, qVar.f257648d);
    }

    public int hashCode() {
        int i16 = a2.y.f778k;
        return (((((Long.hashCode(this.f257645a) * 31) + Long.hashCode(this.f257646b)) * 31) + Long.hashCode(this.f257647c)) * 31) + Long.hashCode(this.f257648d);
    }
}
