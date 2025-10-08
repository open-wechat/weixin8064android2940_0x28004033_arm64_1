package com.tencent.mm.plugin.recharge.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class o0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f145994d;

    public o0(PhoneRechargeUI phoneRechargeUI, int i16) {
        this.f145994d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (i16 == -2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17623, Integer.valueOf(this.f145994d), 2);
        }
    }
}
