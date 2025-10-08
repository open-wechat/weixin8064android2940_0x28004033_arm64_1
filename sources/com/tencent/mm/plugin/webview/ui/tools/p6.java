package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class p6 implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ q6 f176582a;

    public p6(q6 q6Var) {
        this.f176582a = q6Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "OpenLiteApp fail", null);
        q6 q6Var = this.f176582a;
        oq4.l.j(q6Var.f176624i.c(), "webview", ".ui.tools.WebViewUI", q6Var.f176619d, null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "OpenLiteApp success", null);
    }
}
