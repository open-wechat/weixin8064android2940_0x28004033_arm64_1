package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class j4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallShareCouponCardUI f134408d;

    public j4(IPCallShareCouponCardUI iPCallShareCouponCardUI) {
        this.f134408d = iPCallShareCouponCardUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f134408d.finish();
    }
}
