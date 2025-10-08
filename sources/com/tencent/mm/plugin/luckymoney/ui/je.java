package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;
import android.view.View;

/* loaded from: classes10.dex */
public final class je implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138437d;

    public je(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138437d = luckyMoneyNewReceiveUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138437d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var2 = luckyMoneyNewReceiveUI.f137633x;
        if ((r3Var2 != null && r3Var2.isShowing()) && (r3Var = luckyMoneyNewReceiveUI.f137633x) != null) {
            r3Var.dismiss();
        }
        luckyMoneyNewReceiveUI.forceCancel();
        View contentView = luckyMoneyNewReceiveUI.getContentView();
        if (!(contentView != null && contentView.getVisibility() == 8)) {
            View contentView2 = luckyMoneyNewReceiveUI.getContentView();
            if (!(contentView2 != null && contentView2.getVisibility() == 4)) {
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "[showLoading] user cancel & finish", null);
        luckyMoneyNewReceiveUI.finish();
    }
}
