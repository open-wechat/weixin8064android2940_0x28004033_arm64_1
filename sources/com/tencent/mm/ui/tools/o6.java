package com.tencent.mm.ui.tools;

/* loaded from: classes6.dex */
public class o6 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.pluginsdk.ui.tools.f3 f3Var = com.tencent.mm.pluginsdk.ui.tools.f3.f181166r;
        if (f3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.QbCallBackBroadcast", "foregroundRunnable, FilesFloatBallHelper is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.QbCallBackBroadcast", "foregroundRunnable, onEnterPage", null);
        f3Var.E1();
        zh1.x xVar = f3Var.f87724h;
        if (xVar != null) {
            xVar.M(true);
        }
        if (xVar != null) {
            xVar.B0(true);
        }
    }
}
