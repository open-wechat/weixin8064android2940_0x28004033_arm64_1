package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes12.dex */
public class u4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewKeyboardLinearLayout f176743d;

    public u4(WebViewKeyboardLinearLayout webViewKeyboardLinearLayout) {
        this.f176743d = webViewKeyboardLinearLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = this.f176743d;
        if (webViewKeyboardLinearLayout.getRootView() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewKeyboardLinearLayout", "initKbListenerByApi30 rootView null", null);
        } else {
            webViewKeyboardLinearLayout.getRootView().setOnApplyWindowInsetsListener(new t4(this));
        }
    }
}
