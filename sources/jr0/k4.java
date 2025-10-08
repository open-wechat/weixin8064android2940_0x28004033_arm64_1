package jr0;

/* loaded from: classes6.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282673d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(z7 z7Var) {
        super(1);
        this.f282673d = z7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String templateId = (String) obj;
        kotlin.jvm.internal.o.g(templateId, "templateId");
        z7 z7Var = this.f282673d;
        z7Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "reportSwitchTemplateFinish: templateId=".concat(templateId), null);
        if (z7Var.f283126y1) {
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("SCLoadFirstTemplate", "MJShootComposing", "", 0);
            z7Var.f283126y1 = false;
        }
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("SCSwitchTemplate", "MJShootComposing", templateId, 0);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("MCToSC", "MJShootComposing", "", 0);
        zj0.m0 m0Var = (zj0.m0) bv4.n0.c(zj0.m0.class);
        kotlin.jvm.internal.o.d(m0Var);
        zj0.m0.Pf(m0Var, "mjpublisher_sc_switch_template", null, "Completed", null, 8, null);
        zj0.m0.Pf(m0Var, "mjpublisher_sc_apply_template", null, "Completed", null, 8, null);
        zj0.m0.Pf(m0Var, "mjpublisher_first_load_template", null, "Completed", null, 8, null);
        return oh5.f0.f319900a;
    }
}
