package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class y4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallShareCouponUI f134611d;

    public y4(IPCallShareCouponUI iPCallShareCouponUI) {
        this.f134611d = iPCallShareCouponUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f134611d.finish();
    }
}
