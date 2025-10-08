package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class x1 implements Runnable {
    public x1(y1 y1Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = (Runnable) y0.J1.pollFirst();
        if (runnable != null) {
            runnable.run();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "authJsApiQueue processed!", null);
            y0.K1 = false;
        }
    }
}
