package com.tencent.mm.plugin.card.ui;

/* loaded from: classes13.dex */
public class i implements Runnable {
    public i(j jVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcitivityLifecycleListener", "CardAcitivityLifecycleListener on activity from background to foreground\uff01doUpdateOfflineDynamicCard!", null);
        fm1.n nVarMa = gm1.t0.ma();
        if (nVarMa != null) {
            nVarMa.h(um1.h0.EN_DYNAMIC_CODE_SCENE_ENTER_FOREGROUND);
        }
    }
}
