package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class da implements by0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f174041a;

    public da(WebViewUI webViewUI) {
        this.f174041a = webViewUI;
    }

    @Override // by0.b
    public void a(by0.a aVar, by0.a aVar2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "OrientationListener lastOrientation:" + aVar.name() + "; newOrientation:" + aVar2.name(), null);
        WebViewUI webViewUI = this.f174041a;
        webViewUI.B = 4;
        webViewUI.setMMOrientation();
        by0.c cVar = webViewUI.E;
        if (cVar != null) {
            cVar.disable();
        }
    }
}
