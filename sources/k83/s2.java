package k83;

/* loaded from: classes12.dex */
public final class s2 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f287610a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g3 f287611b;

    public s2(com.tencent.mm.ui.widget.dialog.o3 o3Var, g3 g3Var) {
        this.f287610a = o3Var;
        this.f287611b = g3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        this.f287610a.z();
        com.tencent.mm.plugin.multitalk.model.u0.f141340f++;
        if (com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t != null) {
            String str = com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t.f67482d;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProjectReportHelper", "markClickFileScreenProject", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 0L, 1L);
        this.f287611b.f287392a.L6();
    }
}
