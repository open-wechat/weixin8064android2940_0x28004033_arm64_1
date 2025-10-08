package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class l1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f94006d;

    public l1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f94006d = exdeviceConnectWifiUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.l2.c(this.f94006d);
    }
}
