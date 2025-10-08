package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class h2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i2 f93929d;

    public h2(i2 i2Var) {
        this.f93929d = i2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI = this.f93929d.f93956a;
        DeviceProfileHeaderPreference deviceProfileHeaderPreference = (DeviceProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) exdeviceDeviceProfileUI.getPreferenceScreen()).h("device_profile_header");
        int i16 = ExdeviceDeviceProfileUI.f93711z;
        exdeviceDeviceProfileUI.M6(deviceProfileHeaderPreference);
    }
}
