package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.autogen.events.ServiceClickEvent;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class i8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f174789d;

    public i8(n7 n7Var, WebViewUI webViewUI) {
        this.f174789d = webViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMWebView mMWebView;
        WebViewUI webViewUI = this.f174789d;
        if (webViewUI == null || webViewUI.isFinishing() || (mMWebView = webViewUI.f173760g) == null) {
            return;
        }
        xc3.r.INSTANCE.l9(mMWebView, ServiceClickEvent.class);
        if (webViewUI.getSharedPreferences("com.tencent.mm_webview_x5_preferences", 4).getBoolean("forceTrigger", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewStubCallbackAIDLStub", "on service click, test", null);
            new ServiceClickEvent().e();
        }
    }
}
