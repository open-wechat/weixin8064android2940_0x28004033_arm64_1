package am2;

import g32.i4;
import wq4.es2;
import wq4.fs2;

/* loaded from: classes2.dex */
public final class q extends pj0.d {

    /* renamed from: f, reason: collision with root package name */
    public final e f4468f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4469g;

    public q(e action) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f4468f = action;
    }

    @Override // pj0.d
    public void a() {
        p pVar = new p(this);
        t tVar = (t) this.f4468f;
        tVar.getClass();
        tVar.f4446a++;
        bm2.f fVar = new bm2.f(tVar.f4473c);
        long jY0 = tVar.f4474d.y0();
        int i16 = tVar.f4475e ? 3 : 4;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        es2 es2Var = new es2();
        em2.b bVar = fVar.f16995m;
        es2Var.f398459f = bVar.f222080a;
        es2Var.f398460g = bVar.f222081b;
        es2Var.f398466p = null;
        es2Var.f398457d = i4.f235504a.a(6989);
        es2Var.f398462i = jY0;
        es2Var.f398463m = i16;
        es2Var.f398464n = tVar.f4476f;
        es2Var.f398458e = System.currentTimeMillis();
        lVar.f66574a = es2Var;
        lVar.f66575b = new fs2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderunilike";
        lVar.f66577d = 6989;
        fVar.k(lVar.a());
        fVar.j().K(new s(tVar, pVar));
    }

    @Override // pj0.d
    public String d() {
        t tVar = (t) this.f4468f;
        return "id_" + tVar.f4473c.f222085f + '_' + tVar.f4474d.y0() + '_' + tVar.f4475e + '_' + tVar.f4476f + '_' + tVar.f4447b;
    }
}
