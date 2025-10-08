package p62;

/* loaded from: classes8.dex */
public final class i2 implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2 f324825a;

    public i2(k2 k2Var) {
        this.f324825a = k2Var;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        String str = this.f324825a.f324878e;
        StringBuilder sb6 = new StringBuilder("stop fail ");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : null);
        com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        k2 k2Var = this.f324825a;
        String str = k2Var.f324878e;
        tb2.e eVar2 = k2Var.f324877d;
        t21.h hVar = ((h62.i) eVar2.a(h62.i.class)).f259273f;
        if (hVar != null) {
            hVar.f360321e.f360333a = t21.j.Stopped;
        }
        t21.h hVar2 = ((h62.i) eVar2.a(h62.i.class)).f259273f;
        if (hVar2 != null) {
            hVar2.h();
        }
        t21.h hVar3 = ((h62.i) eVar2.a(h62.i.class)).f259273f;
        if (hVar3 != null) {
            hVar3.i();
        }
        t21.h hVar4 = ((h62.i) eVar2.a(h62.i.class)).f259273f;
        if (hVar4 != null) {
            hVar4.f360324h = null;
        }
        ((zd2.v0) eVar2.a(zd2.v0.class)).f444230u4 = null;
        c2 c2Var = k2Var.f324882i;
        if (c2Var != null) {
            ah0.v.V(new t2((b3) c2Var, ((h62.i) eVar2.a(h62.i.class)).f259273f));
        }
        ((h62.i) eVar2.a(h62.i.class)).f259273f = null;
    }
}
