package sb0;

/* loaded from: classes6.dex */
public final class j1 implements com.tencent.mm.app.l2 {

    /* renamed from: d */
    public final /* synthetic */ w1 f354329d;

    public j1(w1 w1Var) {
        this.f354329d = w1Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onAppBackground", null);
        w1 w1Var = this.f354329d;
        w1Var.Ta(1);
        w1Var.Ca(true);
        w1Var.f354396n.sendEmptyMessageDelayed(101, 5000L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onAppBackground, start check release store!", null);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        w1 w1Var = this.f354329d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onAppForeground ".concat(w1Var.f354393h ? "cool start" : "hot start"), null);
        if (w1Var.f354393h) {
            w1Var.f354396n.sendEmptyMessageDelayed(1, 2000L);
        } else {
            w1Var.Ca(false);
        }
        w1Var.Ta(101);
    }
}
