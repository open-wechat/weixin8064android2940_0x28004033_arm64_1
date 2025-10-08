package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class p2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceDeviceProfileUI f94071d;

    public p2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI) {
        this.f94071d = exdeviceDeviceProfileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI = this.f94071d;
        exdeviceDeviceProfileUI.f93722r = null;
        exdeviceDeviceProfileUI.f93724t = false;
        exdeviceDeviceProfileUI.O6();
        ((com.tencent.mm.ui.base.preference.h0) exdeviceDeviceProfileUI.getPreferenceScreen()).notifyDataSetChanged();
    }
}
