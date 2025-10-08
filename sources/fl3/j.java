package fl3;

/* loaded from: classes4.dex */
public final class j extends pb3.a {

    /* renamed from: d */
    public final o f231393d;

    public j(o info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f231393d = info;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        j other = (j) obj;
        kotlin.jvm.internal.o.g(other, "other");
        o oVar = this.f231393d;
        String strD0 = oVar.D0();
        o oVar2 = other.f231393d;
        return kotlin.jvm.internal.o.b(strD0, oVar2.D0()) && oVar.E0() == oVar2.E0();
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        j other = (j) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.j(this.f231393d.E0(), other.f231393d.E0());
    }

    @Override // pb3.a, c75.c
    public int h() {
        return 0;
    }

    @Override // pb3.d
    public String v() {
        String strY0 = this.f231393d.y0();
        kotlin.jvm.internal.o.f(strY0, "getId(...)");
        return strY0;
    }
}
