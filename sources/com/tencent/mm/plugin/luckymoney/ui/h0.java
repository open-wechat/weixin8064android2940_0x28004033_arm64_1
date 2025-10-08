package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class h0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyBusiReceiveUI f138338d;

    public h0(LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI) {
        this.f138338d = luckyMoneyBusiReceiveUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI = this.f138338d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = luckyMoneyBusiReceiveUI.B;
        if (r3Var != null && r3Var.isShowing()) {
            luckyMoneyBusiReceiveUI.B.dismiss();
        }
        luckyMoneyBusiReceiveUI.forceCancel();
        if (luckyMoneyBusiReceiveUI.getContentView().getVisibility() == 8 || luckyMoneyBusiReceiveUI.getContentView().getVisibility() == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "user cancel & finish", null);
            luckyMoneyBusiReceiveUI.finish();
        }
    }
}
