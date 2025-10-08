package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class ad implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bd f173876d;

    public ad(bd bdVar) {
        this.f173876d = bdVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        bd bdVar = this.f173876d;
        if (bdVar.f173944d) {
            int i16 = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).i(bdVar.f173945e);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[8];
            objArr[0] = 2;
            objArr[1] = bdVar.f173945e;
            objArr[2] = Integer.valueOf(bdVar.f173950m.f174083r);
            objArr[3] = Integer.valueOf(bdVar.f173946f);
            objArr[4] = bdVar.f173947g;
            objArr[5] = Integer.valueOf(i16);
            objArr[6] = Integer.valueOf(bdVar.f173948h ? 3 : 2);
            objArr[7] = bdVar.f173950m.e(bdVar.f173949i);
            g0Var.c(23044, objArr);
        }
        if (bdVar.f173944d && !bdVar.f173948h) {
            Bundle bundle = new Bundle();
            bundle.putString("userName", bdVar.f173945e);
            bundle.putString("exportId", bdVar.f173947g);
            com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, bundle, dd.class, null);
            return;
        }
        WebViewUI webViewUI = bdVar.f173950m.f174070e;
        if (webViewUI != null) {
            webViewUI.f173764h2.h0("Contact_Scene", 154);
            bdVar.f173950m.f174070e.H8(bdVar.f173945e);
            gj4.m mVar = bdVar.f173950m.f174070e.f173806x0;
            if (mVar != null && mVar.f247431i) {
                mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + gj4.x2.c("topbar:click", null, mVar.f247439q, mVar.f247440r) + ")", null);
            }
            bdVar.f173950m.f174074i.removeCallbacksAndMessages(null);
        }
    }
}
