package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class n2 implements Runnable {
    public n2(y0 y0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        String strM0 = com.tencent.mm.sdk.platformtools.x8.m0(com.tencent.mm.sdk.platformtools.a3.f181960a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "current top activity: %s", strM0);
        if (strM0 == null || !strM0.equals("WebViewUI")) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "may be not close success", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1589, 7);
    }
}
