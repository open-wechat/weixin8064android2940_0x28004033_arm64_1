package hu0;

/* loaded from: classes14.dex */
public class n1 extends com.tencent.mm.app.k2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f265029d;

    public n1(w1 w1Var) {
        this.f265029d = w1Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "onAppBackground %s", str);
        this.f265029d.f265155p = false;
        if (!w1.d()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "!canCDNCallbackStatistics", null);
            return;
        }
        this.f265029d.f265149g.d();
        ((rd5.t0) rd5.t0.f344539d).g(new m1(this));
        long jBa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.c0.clicfg_cdn_callback_tooslow_crash_backup_wait_time, 120000L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "clicfg_cdn_callback_tooslow_crash_backup_wait_time:" + jBa, null);
        if (jBa != -1) {
            this.f265029d.f265151i = ((rd5.t0) rd5.t0.f344539d).j(this.f265029d.f265153n, jBa);
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "onAppForeground %s", str);
        w1 w1Var = this.f265029d;
        w1Var.f265155p = true;
        if (w1.d()) {
            w1Var.f265149g.c(60000L, 60000L);
            de5.c cVar = w1Var.f265151i;
            if (cVar != null) {
                cVar.cancel(true);
                w1Var.f265151i = null;
            }
        }
    }
}
