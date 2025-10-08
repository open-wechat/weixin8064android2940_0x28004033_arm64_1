package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class h4 implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176088a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176089b;

    public h4(gj4.j jVar, gj4.y2 y2Var) {
        this.f176088a = jVar;
        this.f176089b = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public final void a() {
        gj4.g gVar = this.f176088a.f247399d;
        gj4.y2 y2Var = this.f176089b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":canceled", null);
    }
}
