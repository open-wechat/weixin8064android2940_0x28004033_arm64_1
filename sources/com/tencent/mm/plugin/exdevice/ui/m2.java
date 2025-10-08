package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class m2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceDeviceProfileUI f94018d;

    public m2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI) {
        this.f94018d = exdeviceDeviceProfileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI = this.f94018d;
        exdeviceDeviceProfileUI.f93724t = true;
        exdeviceDeviceProfileUI.O6();
        ((com.tencent.mm.ui.base.preference.h0) exdeviceDeviceProfileUI.getPreferenceScreen()).notifyDataSetChanged();
    }
}
