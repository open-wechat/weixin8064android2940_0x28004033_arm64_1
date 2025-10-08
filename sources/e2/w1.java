package e2;

import j1.e4;
import j1.k3;
import j1.p4;
import j1.r4;

/* loaded from: classes12.dex */
public final class w1 extends d2.c {

    /* renamed from: i, reason: collision with root package name */
    public final j1.u2 f217988i;

    /* renamed from: m, reason: collision with root package name */
    public final j1.u2 f217989m;

    /* renamed from: n, reason: collision with root package name */
    public final i0 f217990n;

    /* renamed from: o, reason: collision with root package name */
    public j1.f1 f217991o;

    /* renamed from: p, reason: collision with root package name */
    public final j1.u2 f217992p;

    /* renamed from: q, reason: collision with root package name */
    public float f217993q;

    /* renamed from: r, reason: collision with root package name */
    public a2.z f217994r;

    public w1() {
        int i16 = z1.k.f441027d;
        this.f217988i = r4.c(new z1.k(z1.k.f441025b), null, 2, null);
        this.f217989m = r4.c(Boolean.FALSE, null, 2, null);
        i0 i0Var = new i0();
        i0Var.f217857e = new v1(this);
        this.f217990n = i0Var;
        this.f217992p = r4.c(Boolean.TRUE, null, 2, null);
        this.f217993q = 1.0f;
    }

    @Override // d2.c
    public boolean b(float f16) {
        this.f217993q = f16;
        return true;
    }

    @Override // d2.c
    public boolean e(a2.z zVar) {
        this.f217994r = zVar;
        return true;
    }

    @Override // d2.c
    public long h() {
        return ((z1.k) ((p4) this.f217988i).getValue()).f441028a;
    }

    @Override // d2.c
    public void i(c2.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        a2.z zVar = this.f217994r;
        i0 i0Var = this.f217990n;
        if (zVar == null) {
            zVar = (a2.z) ((p4) i0Var.f217858f).getValue();
        }
        if (((Boolean) ((p4) this.f217989m).getValue()).booleanValue() && iVar.getLayoutDirection() == i3.s.Rtl) {
            long jZ = iVar.z();
            c2.b bVar = (c2.b) iVar.u();
            long jB = bVar.b();
            bVar.a().c();
            ((c2.d) bVar.f19071a).c(-1.0f, 1.0f, jZ);
            i0Var.e(iVar, this.f217993q, zVar);
            bVar.a().b();
            bVar.c(jB);
        } else {
            i0Var.e(iVar, this.f217993q, zVar);
        }
        j1.u2 u2Var = this.f217992p;
        if (((Boolean) ((p4) u2Var).getValue()).booleanValue()) {
            ((p4) u2Var).setValue(Boolean.FALSE);
        }
    }

    public final void j(String name, float f16, float f17, di5.r content, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(content, "content");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1264894527);
        i0 i0Var = this.f217990n;
        i0Var.getClass();
        b bVar = i0Var.f217854b;
        bVar.getClass();
        bVar.f217749i = name;
        bVar.c();
        if (!(i0Var.f217859g == f16)) {
            i0Var.f217859g = f16;
            i0Var.f217855c = true;
            i0Var.f217857e.invoke();
        }
        if (!(i0Var.f217860h == f17)) {
            i0Var.f217860h = f17;
            i0Var.f217855c = true;
            i0Var.f217857e.invoke();
        }
        j1.g1 g1VarB = j1.l.b(y0Var, 0);
        j1.f1 f1VarA = this.f217991o;
        if (f1VarA == null || f1VarA.a()) {
            f1VarA = j1.k1.a(new e0(bVar), g1VarB);
        }
        this.f217991o = f1VarA;
        f1VarA.b(q1.i.c(-1916507005, true, new u1(content, this)));
        j1.c2.a(f1VarA, new s1(f1VarA), y0Var, 8);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new t1(this, name, f16, f17, content, i16);
    }
}
