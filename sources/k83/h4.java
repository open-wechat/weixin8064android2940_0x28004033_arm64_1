package k83;

/* loaded from: classes12.dex */
public class h4 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f287423a;

    /* renamed from: b */
    public final /* synthetic */ a5 f287424b;

    public h4(a5 a5Var, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f287424b = a5Var;
        this.f287423a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f287423a.z();
        com.tencent.mm.plugin.multitalk.model.u0.f141340f++;
        if (com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t != null) {
            String str = com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t.f67482d;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProjectReportHelper", "markClickFileScreenProject", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 0L, 1L);
        this.f287424b.f287289d.L6();
    }
}
