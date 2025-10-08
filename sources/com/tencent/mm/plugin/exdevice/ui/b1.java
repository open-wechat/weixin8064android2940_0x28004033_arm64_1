package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes13.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f93861d;

    public b1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f93861d = exdeviceConnectWifiUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceConnectWifiUI exdeviceConnectWifiUI = this.f93861d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = exdeviceConnectWifiUI.f93677n;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        exdeviceConnectWifiUI.f93677n.dismiss();
    }
}
