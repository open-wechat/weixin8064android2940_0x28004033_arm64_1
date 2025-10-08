package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceDeviceProfileUI f94056d;

    public o2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI) {
        this.f94056d = exdeviceDeviceProfileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI = this.f94056d;
        DeviceProfileHeaderPreference deviceProfileHeaderPreference = (DeviceProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) exdeviceDeviceProfileUI.getPreferenceScreen()).h("device_profile_header");
        int i16 = ExdeviceDeviceProfileUI.f93711z;
        exdeviceDeviceProfileUI.M6(deviceProfileHeaderPreference);
    }
}
