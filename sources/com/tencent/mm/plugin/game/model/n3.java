package com.tencent.mm.plugin.game.model;

/* loaded from: classes6.dex */
public class n3 implements Runnable {
    public n3(NotifyGameWebviewOperationListener notifyGameWebviewOperationListener) {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "interval:%sms, allow enter url:%s", 1000, NotifyGameWebviewOperationListener.f131753h);
        NotifyGameWebviewOperationListener.f131753h = "";
    }
}
