package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class zb implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f177540d;

    public zb(WebViewUI webViewUI) {
        this.f177540d = webViewUI;
    }

    @Override // di5.a
    public Object invoke() {
        WebViewUI webViewUI = this.f177540d;
        if (webViewUI.getSwipeBackLayout() == null) {
            return null;
        }
        webViewUI.getSwipeBackLayout().setFloatView(webViewUI.f173798u2.f174171b);
        return null;
    }
}
