package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class a1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f93852d;

    public a1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f93852d = exdeviceConnectWifiUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceConnectWifiUI exdeviceConnectWifiUI = this.f93852d;
        exdeviceConnectWifiUI.f93677n = tw4.e1.P(exdeviceConnectWifiUI.getContext(), exdeviceConnectWifiUI.getString(R.string.yv), exdeviceConnectWifiUI.getString(R.string.c53), true, true, new z0(this));
    }
}
