package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class c2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceDeviceProfileUI f93871d;

    public c2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI) {
        this.f93871d = exdeviceDeviceProfileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI = this.f93871d;
        new com.tencent.mm.sdk.platformtools.e4(new b2(this, tw4.e1.P(exdeviceDeviceProfileUI, exdeviceDeviceProfileUI.getString(R.string.yv), this.f93871d.getString(R.string.c2i), true, false, null)), false).c(1000L, 1000L);
    }
}
