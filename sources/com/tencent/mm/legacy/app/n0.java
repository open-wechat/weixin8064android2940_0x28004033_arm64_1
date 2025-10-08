package com.tencent.mm.legacy.app;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes10.dex */
public class n0 extends sg0.x {
    public n0(WeChatSplashStartup weChatSplashStartup) {
    }

    @Override // sg0.t
    public void b() {
        if (j1.a()) {
            ol.i iVar = (ol.i) ol.i.f320405g.b();
            iVar.getClass();
            m2.j("MicroMsg.FirstScreenArrangement2", "[+] bailAllPendingActionsToBeScheduled called.", null);
            ol.g gVar = iVar.f320407b;
            gVar.getClass();
            m2.j("MicroMsg.FirstScreenArrangement2", "[+] PendingActionScheduler.scheduleWatchDog called.", null);
            gVar.sendEmptyMessageDelayed(1, 10000);
        }
    }
}
