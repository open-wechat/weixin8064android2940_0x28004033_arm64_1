package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.mm.ui.search.WebSearchView;
import com.tencent.xweb.WebView;

/* loaded from: classes13.dex */
public class k1 extends com.tencent.mm.plugin.webview.core.n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f174456a;

    public k1(l1 l1Var, z0 z0Var) {
        this.f174456a = l1Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSBaseWebViewUI", "onPageFinished %s", str);
        l1 l1Var = this.f174456a;
        l1Var.f174469c.showOptionMenu(false);
        FTSBaseWebViewUI fTSBaseWebViewUI = l1Var.f174469c;
        if (fTSBaseWebViewUI.f174232o4 == null || fTSBaseWebViewUI.D3) {
            return;
        }
        fTSBaseWebViewUI.getClass();
        l1Var.f174469c.f174232o4.getFtsEditText().d();
        l1Var.f174469c.hideVKB();
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSBaseWebViewUI", "onPageStarted %s", str);
        l1 l1Var = this.f174456a;
        l1Var.f174469c.showOptionMenu(false);
        FTSBaseWebViewUI fTSBaseWebViewUI = l1Var.f174469c;
        WebSearchView webSearchView = fTSBaseWebViewUI.f174232o4;
        if (webSearchView != null && !fTSBaseWebViewUI.D3) {
            webSearchView.getFtsEditText().d();
            fTSBaseWebViewUI.hideVKB();
        }
        mh4.e3.f(fTSBaseWebViewUI.f174237t4, 1);
        mh4.e3.g(fTSBaseWebViewUI.f174237t4, 1, 0, 0, "");
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void i(WebView webView, int i16, String str, String str2) {
        if (str2 != null) {
            l1 l1Var = this.f174456a;
            if (str2.equals(l1Var.f174469c.t7())) {
                mh4.e3.f(l1Var.f174469c.f174237t4, 16);
            }
        }
    }
}
