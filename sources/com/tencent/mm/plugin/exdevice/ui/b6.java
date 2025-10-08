package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes7.dex */
public class b6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankInfoUI f93866d;

    public b6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f93866d = exdeviceRankInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f93866d;
        i5 i5Var = exdeviceRankInfoUI.f93790f;
        i5Var.f93960e = exdeviceRankInfoUI.C;
        i5Var.g(exdeviceRankInfoUI.R);
        exdeviceRankInfoUI.f93790f.notifyDataSetChanged();
        ExdeviceRankInfoUI.M6(exdeviceRankInfoUI);
    }
}
