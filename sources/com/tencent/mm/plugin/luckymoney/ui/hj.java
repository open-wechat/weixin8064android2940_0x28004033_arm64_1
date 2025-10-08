package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class hj implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138361d;

    public hj(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI) {
        this.f138361d = luckyMoneyNotHookReceiveUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138361d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = luckyMoneyNotHookReceiveUI.f137826x;
        if (r3Var != null && r3Var.isShowing()) {
            luckyMoneyNotHookReceiveUI.f137826x.dismiss();
        }
        luckyMoneyNotHookReceiveUI.forceCancel();
        if (luckyMoneyNotHookReceiveUI.getContentView().getVisibility() == 8 || luckyMoneyNotHookReceiveUI.getContentView().getVisibility() == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "user cancel & finish", null);
            luckyMoneyNotHookReceiveUI.finish();
        }
    }
}
