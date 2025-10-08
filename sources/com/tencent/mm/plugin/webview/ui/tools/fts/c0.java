package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.xweb.WebView;

/* loaded from: classes13.dex */
public class c0 extends com.tencent.mm.plugin.webview.core.n1 {

    /* renamed from: a */
    public final /* synthetic */ e0 f174352a;

    public c0(e0 e0Var, m mVar) {
        this.f174352a = e0Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) {
        e0 e0Var = this.f174352a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "scene %d, onPageFinished %s", Integer.valueOf(e0Var.f174373c.K3), str);
        e0Var.f174373c.showOptionMenu(false);
        BaseSOSWebViewUI baseSOSWebViewUI = e0Var.f174373c;
        if (baseSOSWebViewUI.f174193s4 != null && !baseSOSWebViewUI.D3) {
            baseSOSWebViewUI.getClass();
            e0Var.f174373c.f174193s4.d();
            e0Var.f174373c.hideVKB();
        }
        BaseSOSWebViewUI baseSOSWebViewUI2 = e0Var.f174373c;
        boolean z16 = baseSOSWebViewUI2.f174289q3;
        if (z16) {
            return;
        }
        mh4.e2.e(baseSOSWebViewUI2.K3, baseSOSWebViewUI2.f174290r3, baseSOSWebViewUI2.f174291s3, true, baseSOSWebViewUI2.O3, baseSOSWebViewUI2.M3, "", z16, baseSOSWebViewUI2.S3);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        e0 e0Var = this.f174352a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "scene %d,onPageStarted %s", Integer.valueOf(e0Var.f174373c.K3), str);
        e0Var.f174373c.showOptionMenu(false);
        BaseSOSWebViewUI baseSOSWebViewUI = e0Var.f174373c;
        if (baseSOSWebViewUI.f174193s4 != null && !baseSOSWebViewUI.D3) {
            baseSOSWebViewUI.getClass();
            e0Var.f174373c.f174193s4.d();
            e0Var.f174373c.hideVKB();
        }
        BaseSOSWebViewUI baseSOSWebViewUI2 = e0Var.f174373c;
        boolean z16 = baseSOSWebViewUI2.f174289q3;
        if (z16) {
            return;
        }
        mh4.e2.f(baseSOSWebViewUI2.K3, baseSOSWebViewUI2.f174290r3, baseSOSWebViewUI2.f174291s3, true, baseSOSWebViewUI2.O3, baseSOSWebViewUI2.M3, "", z16, baseSOSWebViewUI2.S3);
    }
}
