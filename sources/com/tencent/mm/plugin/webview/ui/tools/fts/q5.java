package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.SystemClock;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class q5 extends wp4.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r5 f174567d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s5 f174568e;

    public q5(s5 s5Var, r5 r5Var) {
        this.f174568e = s5Var;
        this.f174567d = r5Var;
    }

    @Override // wp4.c
    public void onRelease() {
    }

    @Override // wp4.c
    public void onShake(boolean z16) {
        BaseWebSearchWebView webView;
        com.tencent.mm.sdk.platformtools.m2.j("WebSearchShakeCheckingManager", "onShake", null);
        s5 s5Var = this.f174568e;
        long j16 = s5Var.f174604b;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (s5Var.f174605c) {
            if (jElapsedRealtime < 1000) {
                return;
            }
        } else if (jElapsedRealtime < 1200) {
            return;
        }
        s5Var.f174604b = SystemClock.elapsedRealtime();
        s5Var.f174605c = true;
        r5 r5Var = this.f174567d;
        if (r5Var != null) {
            StringBuilder sb6 = new StringBuilder("startCheck , deviceMotionMonitor onshake. uiWebView = ");
            ik4.x xVar = ((ik4.h) r5Var).f270637a;
            vh4.c cVar = xVar.f381850a;
            sb6.append(cVar != null ? cVar.getWebView() : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchJSApi", sb6.toString(), null);
            vh4.c cVar2 = xVar.f381850a;
            if (cVar2 == null || (webView = cVar2.getWebView()) == null) {
                return;
            }
            ik4.g gVar = new ik4.g(webView, gj4.x2.c(xVar.f270691e, null, false, webView.getRandomStr()), xVar);
            if (com.tencent.mm.sdk.platformtools.x3.e()) {
                gVar.run();
            } else {
                com.tencent.mm.sdk.platformtools.x3.h(gVar);
            }
        }
    }
}
