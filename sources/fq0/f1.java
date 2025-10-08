package fq0;

/* loaded from: classes6.dex */
public final class f1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f232728d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f232729e;

    public f1(d1 d1Var, s1 s1Var) {
        this.f232728d = d1Var;
        this.f232729e = s1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        dq0.b bVarA;
        dq0.e eVar = (dq0.e) obj;
        kotlin.jvm.internal.o.d(eVar);
        this.f232728d.setColorStyleState$plugin_mj_template_release(eVar);
        dq0.m mVar = eVar.f215434c;
        if (mVar instanceof dq0.k ? true : mVar instanceof dq0.l ? true : mVar instanceof dq0.i) {
            s1 s1Var = this.f232729e;
            s1Var.getClass();
            dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
            dq0.b bVarA2 = null;
            if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
                String str = dVar.f215428a.f29674b;
                dq0.b bVar = s1Var.B;
                if (bVar != null) {
                    kotlin.jvm.internal.o.d(str);
                    bVarA = dq0.b.a(bVar, null, null, str, null, null, 27, null);
                } else {
                    bVarA = null;
                }
                s1Var.B = bVarA;
                dq0.b bVar2 = s1Var.E;
                if (bVar2 != null) {
                    kotlin.jvm.internal.o.d(str);
                    bVarA2 = dq0.b.a(bVar2, null, null, str, null, null, 27, null);
                }
                s1Var.E = bVarA2;
                d1 d1Var = (d1) s1Var.f65158w;
                if (d1Var != null && d1Var.isShown()) {
                    s1Var.t4();
                } else {
                    s1Var.f232791J = true;
                }
            }
        }
    }
}
