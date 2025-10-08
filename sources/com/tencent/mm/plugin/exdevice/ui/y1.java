package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceDeviceProfileUI f94181d;

    public y1(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI) {
        this.f94181d = exdeviceDeviceProfileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI = this.f94181d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = exdeviceDeviceProfileUI.f93713f;
        if (r3Var != null && r3Var.isShowing()) {
            exdeviceDeviceProfileUI.f93713f.dismiss();
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var2 = exdeviceDeviceProfileUI.f93712e;
        if (r3Var2 == null || !r3Var2.isShowing()) {
            return;
        }
        exdeviceDeviceProfileUI.f93712e.dismiss();
    }
}
