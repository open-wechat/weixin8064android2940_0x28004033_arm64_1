package com.tencent.mm.plugin.collect.reward.ui;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90916d;

    public t(QrRewardMainUI qrRewardMainUI) {
        this.f90916d = qrRewardMainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f90916d.showVKB();
    }
}
