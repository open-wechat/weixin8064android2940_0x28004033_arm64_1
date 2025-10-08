package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes10.dex */
public class a4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallShareCouponCardUI f134277d;

    public a4(IPCallShareCouponCardUI iPCallShareCouponCardUI) {
        this.f134277d = iPCallShareCouponCardUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        oq4.l.j(this.f134277d.getContext(), "account", ".ui.FacebookAuthUI", new Intent(), null);
    }
}
