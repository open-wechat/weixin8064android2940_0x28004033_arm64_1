package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class ye implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f139063d;

    public ye(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2) {
        this.f139063d = luckyMoneyNewYearReceiveUIV2;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f139063d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = luckyMoneyNewYearReceiveUIV2.B;
        if (r3Var != null && r3Var.isShowing()) {
            luckyMoneyNewYearReceiveUIV2.B.dismiss();
        }
        luckyMoneyNewYearReceiveUIV2.forceCancel();
        if (luckyMoneyNewYearReceiveUIV2.getContentView().getVisibility() == 8 || luckyMoneyNewYearReceiveUIV2.getContentView().getVisibility() == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "usr cancel, & visibility not visiable, so finish", null);
            luckyMoneyNewYearReceiveUIV2.finish();
        }
    }
}
