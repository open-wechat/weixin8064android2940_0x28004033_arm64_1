package com.tencent.mm.plugin.webview.ui.tools;

import java.util.Iterator;

/* loaded from: classes6.dex */
public class ac implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f173875d;

    public ac(WebViewUI webViewUI) {
        this.f173875d = webViewUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        WebViewUI webViewUI = this.f173875d;
        webViewUI.C1.F(webViewUI.f173756e3);
        webViewUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "resetFloatBallInfo", null);
        gj4.m mVar = webViewUI.f173806x0;
        if (mVar != null && mVar.f247431i) {
            webViewUI.D8(true, true);
        }
        webViewUI.P2.f(webViewUI.C1.a0());
        com.tencent.mm.plugin.webview.ui.tools.floatball.x xVar = webViewUI.C1.V0;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(xVar.f174182b)) {
            webViewUI.setMMTitle(xVar.f174182b);
        }
        ed edVar = webViewUI.f173777n2;
        if (edVar != null) {
            edVar.n();
        }
        try {
            xVar.f174181a = false;
            Iterator it = xVar.f174183c.iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.webview.ui.tools.floatball.e eVar = (com.tencent.mm.plugin.webview.ui.tools.floatball.e) it.next();
                ((n7) webViewUI.C2).f1(eVar.f174139a, eVar.f174140b);
            }
            xVar.f174181a = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "resetFloatBallInfo ex = %s ", e16.getMessage());
        }
    }
}
