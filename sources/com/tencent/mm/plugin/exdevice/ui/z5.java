package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes7.dex */
public class z5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankInfoUI f94193d;

    public z5(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94193d = exdeviceRankInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = ExdeviceRankInfoUI.W;
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94193d;
        exdeviceRankInfoUI.Q6(true);
        if (!exdeviceRankInfoUI.N) {
            exdeviceRankInfoUI.S6();
        } else {
            exdeviceRankInfoUI.f93790f.g(exdeviceRankInfoUI.R);
            exdeviceRankInfoUI.f93790f.notifyDataSetChanged();
        }
    }
}
