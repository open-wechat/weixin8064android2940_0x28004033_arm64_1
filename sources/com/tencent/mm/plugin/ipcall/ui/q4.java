package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class q4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallShareCouponCardUI f134515d;

    public q4(IPCallShareCouponCardUI iPCallShareCouponCardUI) {
        this.f134515d = iPCallShareCouponCardUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        IPCallShareCouponCardUI iPCallShareCouponCardUI = this.f134515d;
        iPCallShareCouponCardUI.f134207q = tw4.e1.P(iPCallShareCouponCardUI.getContext(), iPCallShareCouponCardUI.getContext().getString(R.string.f46545yv), iPCallShareCouponCardUI.getContext().getString(R.string.f49148k23), true, true, new p4(this));
        iPCallShareCouponCardUI.f134205o.b(iPCallShareCouponCardUI, iPCallShareCouponCardUI.getContext());
    }
}
