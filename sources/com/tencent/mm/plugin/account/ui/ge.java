package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class ge implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69562d;

    public ge(RegByMobileRegAIOUI regByMobileRegAIOUI) {
        this.f69562d = regByMobileRegAIOUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = RegByMobileRegAIOUI.X;
        this.f69562d.P6();
        l01.a.e("RE200_250");
    }
}
