package go3;

/* loaded from: classes9.dex */
public class d0 implements com.tencent.mm.plugin.scanner.view.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q20.k f254855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f254856b;

    public d0(p pVar, q20.k kVar) {
        this.f254856b = pVar;
        this.f254855a = kVar;
    }

    @Override // com.tencent.mm.plugin.scanner.view.r
    public void a(com.tencent.mm.plugin.scanner.view.s sVar) {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        Object obj = this.f254855a;
        s1VarD.d((com.tencent.mm.modelbase.n1) obj);
        p pVar = this.f254856b;
        wn3.h hVar = pVar.f254999v;
        if (hVar != null) {
            hVar.a(1, null);
        }
        p.c(pVar, (com.tencent.mm.modelbase.n1) obj);
    }
}
