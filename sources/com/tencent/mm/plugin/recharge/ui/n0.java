package com.tencent.mm.plugin.recharge.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class n0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ me4.b1 f145988d;

    /* renamed from: e */
    public final /* synthetic */ int f145989e;

    /* renamed from: f */
    public final /* synthetic */ PhoneRechargeUI f145990f;

    public n0(PhoneRechargeUI phoneRechargeUI, me4.b1 b1Var, int i16) {
        this.f145990f = phoneRechargeUI;
        this.f145988d = b1Var;
        this.f145989e = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        PhoneRechargeUI.L6(this.f145990f, this.f145988d);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17623, Integer.valueOf(this.f145989e), 1);
    }
}
