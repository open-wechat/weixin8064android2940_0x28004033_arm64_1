package com.tencent.mm.plugin.fts.ui;

/* loaded from: classes9.dex */
public class v2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FTSServiceNotifyUI f129865d;

    public v2(FTSServiceNotifyUI fTSServiceNotifyUI) {
        this.f129865d = fTSServiceNotifyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSServiceNotifyUI fTSServiceNotifyUI = this.f129865d;
        if (fTSServiceNotifyUI.isFinishing() || fTSServiceNotifyUI.isDestroyed()) {
            return;
        }
        fTSServiceNotifyUI.f129595i.getFtsEditText().m();
        fTSServiceNotifyUI.f129595i.getFtsEditText().s();
    }
}
