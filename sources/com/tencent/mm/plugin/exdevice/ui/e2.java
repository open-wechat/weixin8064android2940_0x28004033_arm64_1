package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class e2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f93893d;

    /* renamed from: e */
    public final /* synthetic */ ExdeviceDeviceProfileUI f93894e;

    public e2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f93894e = exdeviceDeviceProfileUI;
        this.f93893d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI = this.f93894e;
        exdeviceDeviceProfileUI.f93713f = tw4.e1.P(exdeviceDeviceProfileUI.getContext(), "", exdeviceDeviceProfileUI.getString(R.string.zq), true, true, new d2(this));
    }
}
