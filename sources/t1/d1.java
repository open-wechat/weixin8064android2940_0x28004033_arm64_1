package t1;

import java.util.Set;

/* loaded from: classes12.dex */
public final class d1 extends e {

    /* renamed from: m, reason: collision with root package name */
    public final e f360124m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f360125n;

    public d1(e eVar, di5.l lVar, di5.l lVar2, boolean z16) {
        di5.l lVar3;
        di5.l lVar4;
        super(0, s.f360190h, z.j(lVar, (eVar == null || (lVar4 = eVar.f360126f) == null) ? ((d) z.f360220h.get()).f360126f : lVar4, z16), z.b(lVar2, (eVar == null || (lVar3 = eVar.f360127g) == null) ? ((d) z.f360220h.get()).f360127g : lVar3));
        this.f360124m = eVar;
        this.f360125n = z16;
    }

    public final e A() {
        e eVar = this.f360124m;
        if (eVar != null) {
            return eVar;
        }
        Object obj = z.f360220h.get();
        kotlin.jvm.internal.o.f(obj, "currentGlobalSnapshot.get()");
        return (e) obj;
    }

    @Override // t1.e, t1.m
    public void c() {
        this.f360161c = true;
    }

    @Override // t1.m
    public int d() {
        return A().d();
    }

    @Override // t1.m
    public s e() {
        return A().e();
    }

    @Override // t1.e, t1.m
    public boolean g() {
        return A().g();
    }

    @Override // t1.e, t1.m
    public void j(m snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        m0.a();
        throw null;
    }

    @Override // t1.e, t1.m
    public void k(m snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        m0.a();
        throw null;
    }

    @Override // t1.e, t1.m
    public void l() {
        A().l();
    }

    @Override // t1.e, t1.m
    public void m(z0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        A().m(state);
    }

    @Override // t1.m
    public void p(int i16) {
        m0.a();
        throw null;
    }

    @Override // t1.m
    public void q(s value) {
        kotlin.jvm.internal.o.g(value, "value");
        m0.a();
        throw null;
    }

    @Override // t1.e, t1.m
    public m r(di5.l lVar) {
        return !this.f360125n ? z.g(A().r(null), lVar) : A().r(z.j(lVar, this.f360126f, true));
    }

    @Override // t1.e
    public p t() {
        return A().t();
    }

    @Override // t1.e
    public Set u() {
        return A().u();
    }

    @Override // t1.e
    public void x(Set set) {
        m0.a();
        throw null;
    }

    @Override // t1.e
    public e y(di5.l lVar, di5.l lVar2) {
        di5.l lVarJ = z.j(lVar, this.f360126f, true);
        di5.l lVarB = z.b(lVar2, this.f360127g);
        return !this.f360125n ? new d1(A().y(null, lVarB), lVarJ, lVarB, false) : A().y(lVarJ, lVarB);
    }
}
