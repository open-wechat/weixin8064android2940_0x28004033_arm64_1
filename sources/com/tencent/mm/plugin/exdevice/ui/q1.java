package com.tencent.mm.plugin.exdevice.ui;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class q1 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f94082d;

    public q1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f94082d = exdeviceConnectWifiUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 6 && i16 != 5) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "on next Key down.", null);
        ExdeviceConnectWifiUI.K6(this.f94082d);
        return true;
    }
}
