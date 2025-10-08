package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class t3 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176402d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176403e;

    public t3(gj4.j jVar, gj4.y2 y2Var) {
        this.f176402d = jVar;
        this.f176403e = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "deleteBizArticle click canceled", null);
        gj4.g gVar = this.f176402d.f247399d;
        gj4.y2 y2Var = this.f176403e;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":cancel", null);
    }
}
