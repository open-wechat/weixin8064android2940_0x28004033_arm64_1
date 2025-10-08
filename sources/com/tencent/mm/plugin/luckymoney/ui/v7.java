package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class v7 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138914d;

    public v7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138914d = luckyMoneyNewDetailUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Dialog dialog;
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138914d;
        Dialog dialog2 = luckyMoneyNewDetailUI.Q;
        boolean z16 = false;
        if (dialog2 != null && dialog2.isShowing()) {
            z16 = true;
        }
        if (z16 && (dialog = luckyMoneyNewDetailUI.Q) != null) {
            dialog.dismiss();
        }
        luckyMoneyNewDetailUI.forceCancel();
        y13.a aVar = luckyMoneyNewDetailUI.f137483b3;
        if (aVar != null) {
            aVar.e();
        }
        if (luckyMoneyNewDetailUI.getContentView().getVisibility() == 8 || luckyMoneyNewDetailUI.getContentView().getVisibility() == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "user cancel & finish", null);
            luckyMoneyNewDetailUI.finish();
        }
    }
}
