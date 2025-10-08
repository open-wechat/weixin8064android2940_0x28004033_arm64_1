package qe0;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final e f335873a;

    /* renamed from: b, reason: collision with root package name */
    public final e f335874b;

    public g(e doodleBean, e lastDoodleBean) {
        kotlin.jvm.internal.o.g(doodleBean, "doodleBean");
        kotlin.jvm.internal.o.g(lastDoodleBean, "lastDoodleBean");
        this.f335873a = doodleBean;
        this.f335874b = lastDoodleBean;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.o.b(this.f335873a, gVar.f335873a) && kotlin.jvm.internal.o.b(this.f335874b, gVar.f335874b);
    }

    public int hashCode() {
        return (this.f335873a.hashCode() * 31) + this.f335874b.hashCode();
    }

    public String toString() {
        return "DoodleState(doodleBean=" + this.f335873a + ", lastDoodleBean=" + this.f335874b + ')';
    }
}
