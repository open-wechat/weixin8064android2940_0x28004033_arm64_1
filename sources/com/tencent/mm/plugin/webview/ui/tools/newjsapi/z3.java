package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class z3 implements com.tencent.mm.ui.widget.snackbar.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176541a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176542b;

    public z3(gj4.j jVar, gj4.y2 y2Var) {
        this.f176541a = jVar;
        this.f176542b = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void a() {
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void onHide() {
        gj4.g gVar = this.f176541a.f247399d;
        gj4.y2 y2Var = this.f176542b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void onShow() {
    }
}
