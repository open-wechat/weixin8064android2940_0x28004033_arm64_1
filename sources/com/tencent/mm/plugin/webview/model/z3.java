package com.tencent.mm.plugin.webview.model;

/* loaded from: classes6.dex */
public final class z3 extends com.tencent.mm.app.k2 {

    /* renamed from: d */
    public final /* synthetic */ c4 f173169d;

    public z3(c4 c4Var) {
        this.f173169d = c4Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        w3 w3Var = new w3(this.f173169d, this);
        ((rd5.t0) rd5.t0.f344539d).h(new y3(w3Var), "MicroMsg.WebViewEventReporter");
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        x3 x3Var = new x3(this.f173169d, this);
        ((rd5.t0) rd5.t0.f344539d).h(new y3(x3Var), "MicroMsg.WebViewEventReporter");
    }
}
