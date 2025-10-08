package com.tencent.mm.plugin.login_exdevice.ui;

import rg0.j1;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LoginAsExDeviceUI f136325d;

    public a(LoginAsExDeviceUI loginAsExDeviceUI) {
        this.f136325d = loginAsExDeviceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LoginAsExDeviceUI loginAsExDeviceUI = this.f136325d;
        j1.d().g(new d13.a(loginAsExDeviceUI.f136316s, loginAsExDeviceUI.f136317t));
    }
}
