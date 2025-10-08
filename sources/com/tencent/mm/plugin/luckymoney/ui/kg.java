package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class kg implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f138487d;

    public kg(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        this.f138487d = luckyMoneyNewYearSendUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI = this.f138487d;
        Dialog dialog = luckyMoneyNewYearSendUI.G;
        if (dialog != null && dialog.isShowing()) {
            luckyMoneyNewYearSendUI.G.dismiss();
        }
        if (luckyMoneyNewYearSendUI.getContentView().getVisibility() == 8 || luckyMoneyNewYearSendUI.getContentView().getVisibility() == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "usr cancel, & visibility not visiable, so finish", null);
            luckyMoneyNewYearSendUI.finish();
        }
        luckyMoneyNewYearSendUI.forceCancel();
    }
}
