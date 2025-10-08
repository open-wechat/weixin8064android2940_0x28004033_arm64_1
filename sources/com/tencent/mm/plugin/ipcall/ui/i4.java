package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class i4 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallShareCouponCardUI f134397d;

    public i4(IPCallShareCouponCardUI iPCallShareCouponCardUI) {
        this.f134397d = iPCallShareCouponCardUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        try {
            this.f134397d.finish();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallShareCouponCardUI", "loadFromSystemAddressBook error: %s", e16.getMessage());
        }
    }
}
