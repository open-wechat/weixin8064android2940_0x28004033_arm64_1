package com.tencent.mm.plugin.fts.ui;

/* loaded from: classes9.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSWXPayNotifyUI f129759d;

    public g3(FTSWXPayNotifyUI fTSWXPayNotifyUI) {
        this.f129759d = fTSWXPayNotifyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSWXPayNotifyUI fTSWXPayNotifyUI = this.f129759d;
        if (fTSWXPayNotifyUI.isFinishing() || fTSWXPayNotifyUI.isDestroyed()) {
            return;
        }
        fTSWXPayNotifyUI.f129595i.getFtsEditText().m();
        fTSWXPayNotifyUI.f129595i.getFtsEditText().s();
    }
}
