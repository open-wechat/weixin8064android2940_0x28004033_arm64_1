package com.tencent.mm.plugin.exdevice.ui;

import android.text.Editable;
import android.text.Selection;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f93892d;

    public e1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f93892d = exdeviceConnectWifiUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = ExdeviceConnectWifiUI.f93670J;
        ExdeviceConnectWifiUI exdeviceConnectWifiUI = this.f93892d;
        if (!x8.K0(exdeviceConnectWifiUI.O6())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "User has input password.", null);
            return;
        }
        exdeviceConnectWifiUI.f93674h.setText(exdeviceConnectWifiUI.f93679p.f349732f);
        Editable text = exdeviceConnectWifiUI.f93674h.getText();
        if (text != null) {
            Selection.setSelection(text, text.length());
        }
    }
}
