package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class c1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f93870d;

    public c1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f93870d = exdeviceConnectWifiUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        ExdeviceConnectWifiUI exdeviceConnectWifiUI = this.f93870d;
        AppCompatActivity context = exdeviceConnectWifiUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        exdeviceConnectWifiUI.finish();
    }
}
