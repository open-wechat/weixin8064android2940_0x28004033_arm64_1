package vn5;

/* loaded from: classes14.dex */
public class e0 implements rn5.f {

    /* renamed from: d */
    public final /* synthetic */ k0 f385118d;

    /* renamed from: e */
    public final /* synthetic */ f0 f385119e;

    public e0(f0 f0Var, k0 k0Var) {
        this.f385119e = f0Var;
        this.f385118d = k0Var;
    }

    @Override // tn5.b
    public void call(Object obj) {
        rn5.s sVar;
        rn5.d dVar = (rn5.d) ((rn5.g) obj);
        co5.e eVar = dVar.f347590a;
        k0 k0Var = this.f385118d;
        eVar.a(k0Var);
        rn5.p pVar = this.f385119e.f385121a;
        int i16 = k0.f385145d;
        rn5.s sVar2 = (rn5.s) k0Var.get();
        rn5.s sVar3 = l0.f385146h;
        if (sVar2 != co5.g.f25601a && sVar2 == (sVar = l0.f385146h)) {
            rn5.s sVarA = k0Var.a(pVar);
            if (!k0Var.compareAndSet(sVar, sVarA)) {
                sVarA.c();
            }
        }
        dVar.f347590a.c();
    }
}
