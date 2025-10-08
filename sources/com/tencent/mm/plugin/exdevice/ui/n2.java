package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class n2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceDeviceProfileUI f94035d;

    public n2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI) {
        this.f94035d = exdeviceDeviceProfileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI = this.f94035d;
        exdeviceDeviceProfileUI.f93724t = true;
        exdeviceDeviceProfileUI.O6();
        ((com.tencent.mm.ui.base.preference.h0) exdeviceDeviceProfileUI.getPreferenceScreen()).notifyDataSetChanged();
    }
}
