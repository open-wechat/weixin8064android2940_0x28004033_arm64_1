package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;

/* loaded from: classes6.dex */
public final class jc implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176159a;

    public jc(gj4.j jVar) {
        this.f176159a = jVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        Context context = this.f176159a.f247396a;
        WebViewUI webViewUI = context instanceof WebViewUI ? (WebViewUI) context : null;
        if (webViewUI == null || str == null) {
            return;
        }
        webViewUI.f173806x0.K(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        gj4.m mVar;
        Context context = this.f176159a.f247396a;
        WebViewUI webViewUI = context instanceof WebViewUI ? (WebViewUI) context : null;
        if (webViewUI == null || (mVar = webViewUI.f173806x0) == null) {
            return;
        }
        mVar.K("[DELETE_EMOTION]");
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        gj4.m mVar;
        Context context = this.f176159a.f247396a;
        WebViewUI webViewUI = context instanceof WebViewUI ? (WebViewUI) context : null;
        if (webViewUI == null || (mVar = webViewUI.f173806x0) == null) {
            return;
        }
        mVar.K("[DONE_EMOTION]");
    }
}
