package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class v1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138902d;

    public v1(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138902d = luckyMoneyDetailUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138902d;
        Dialog dialog = luckyMoneyDetailUI.Q;
        if (dialog != null && dialog.isShowing()) {
            luckyMoneyDetailUI.Q.dismiss();
        }
        luckyMoneyDetailUI.forceCancel();
        y13.a aVar = luckyMoneyDetailUI.f137361b3;
        if (aVar != null) {
            aVar.e();
        }
        if (luckyMoneyDetailUI.getContentView().getVisibility() == 8 || luckyMoneyDetailUI.getContentView().getVisibility() == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "user cancel & finish", null);
            luckyMoneyDetailUI.finish();
        }
    }
}
