package go3;

/* loaded from: classes9.dex */
public class t implements com.tencent.mm.plugin.scanner.view.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f255034a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f255035b;

    public t(p pVar, com.tencent.mm.modelbase.n1 n1Var) {
        this.f255035b = pVar;
        this.f255034a = n1Var;
    }

    @Override // com.tencent.mm.plugin.scanner.view.r
    public void a(com.tencent.mm.plugin.scanner.view.s sVar) {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        com.tencent.mm.modelbase.n1 n1Var = this.f255034a;
        s1VarD.d(n1Var);
        p pVar = this.f255035b;
        wn3.h hVar = pVar.f254999v;
        if (hVar != null) {
            hVar.a(1, null);
        }
        p.c(pVar, n1Var);
    }
}
