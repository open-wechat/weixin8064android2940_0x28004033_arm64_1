package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes7.dex */
public class i6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceRankInfoUI f93973d;

    public i6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f93973d = exdeviceRankInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f93973d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = exdeviceRankInfoUI.f93800s;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        exdeviceRankInfoUI.f93800s.dismiss();
        exdeviceRankInfoUI.f93800s = null;
    }
}
