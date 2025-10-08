package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class d1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f93878d;

    public d1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f93878d = exdeviceConnectWifiUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f93878d.finish();
    }
}
