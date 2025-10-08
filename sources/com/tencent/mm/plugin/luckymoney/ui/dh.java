package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class dh implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138190d;

    public dh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138190d = luckyMoneyNewYearSendUIV2;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138190d;
        Dialog dialog = luckyMoneyNewYearSendUIV2.A1;
        if (dialog != null && dialog.isShowing()) {
            luckyMoneyNewYearSendUIV2.A1.dismiss();
        }
        if (luckyMoneyNewYearSendUIV2.getContentView().getVisibility() == 8 || luckyMoneyNewYearSendUIV2.getContentView().getVisibility() == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "usr cancel, & visibility not visiable, so finish", null);
            luckyMoneyNewYearSendUIV2.finish();
        }
        luckyMoneyNewYearSendUIV2.forceCancel();
    }
}
