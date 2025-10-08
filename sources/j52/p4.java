package j52;

/* loaded from: classes.dex */
public final class p4 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q4 f277173d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f277174e;

    public p4(q4 q4Var, di5.l lVar) {
        this.f277173d = q4Var;
        this.f277174e = lVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        String str = this.f277173d.f277191e;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        z3Var.b(str, fx1.b.c(), "person_page_more_recent_switch_pop_cancel", "");
        this.f277174e.invoke(Boolean.FALSE);
    }
}
