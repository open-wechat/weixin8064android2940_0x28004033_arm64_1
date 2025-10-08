package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class u4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallShareCouponUI f134550d;

    public u4(IPCallShareCouponUI iPCallShareCouponUI) {
        this.f134550d = iPCallShareCouponUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        try {
            this.f134550d.finish();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallShareCouponUI", "IPCallShareCouponUI error: %s", e16.getMessage());
        }
    }
}
