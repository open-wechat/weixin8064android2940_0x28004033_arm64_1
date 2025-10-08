package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public final class x implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f175400d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f175401e;

    public x(gj4.j jVar, gj4.y2 y2Var) {
        this.f175400d = jVar;
        this.f175401e = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(32227, "4,0,0,0");
        this.f175400d.f247399d.c(this.f175401e.f247558c, "choosePassport:cancel", null);
    }
}
