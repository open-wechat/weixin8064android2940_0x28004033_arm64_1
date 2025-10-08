package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public final class pc extends com.tencent.mm.plugin.webview.core.g3 {

    /* renamed from: b */
    public final nc f176593b = new nc(this, null);

    /* renamed from: c */
    public final oc f176594c = new oc(this, null);

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f176595d;

    public pc(WebViewUI webViewUI) {
        this.f176595d = webViewUI;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public com.tencent.mm.plugin.webview.core.n1 b() {
        return this.f176593b;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public com.tencent.mm.plugin.webview.core.d3 d() {
        return this.f176594c;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public int e() {
        return this.f176595d.B;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean g(WebView webView, int i16, String str, String str2) {
        WebViewUI webViewUI = this.f176595d;
        if (webViewUI.getIntent().getBooleanExtra("hide_close_btn", false)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUI", "page load error. reallow close and return", null);
            webViewUI.setBackBtnVisible(true);
            webViewUI.getIntent().putExtra("hide_close_btn", false);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean u() {
        WebViewUI webViewUI = this.f176595d;
        return webViewUI.W1 || webViewUI.X1 || webViewUI.isFinishing();
    }
}
