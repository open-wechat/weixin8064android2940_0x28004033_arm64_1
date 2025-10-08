package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class re implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUI f138756d;

    public re(LuckyMoneyNewYearReceiveUI luckyMoneyNewYearReceiveUI) {
        this.f138756d = luckyMoneyNewYearReceiveUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        LuckyMoneyNewYearReceiveUI luckyMoneyNewYearReceiveUI = this.f138756d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = luckyMoneyNewYearReceiveUI.A;
        if (r3Var != null && r3Var.isShowing()) {
            luckyMoneyNewYearReceiveUI.A.dismiss();
        }
        luckyMoneyNewYearReceiveUI.forceCancel();
        if (luckyMoneyNewYearReceiveUI.getContentView().getVisibility() == 8 || luckyMoneyNewYearReceiveUI.getContentView().getVisibility() == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "usr cancel, & visibility not visiable, so finish", null);
            luckyMoneyNewYearReceiveUI.finish();
        }
    }
}
