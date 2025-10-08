package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class da implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138179d;

    public da(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138179d = luckyMoneyNewPrepareUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Dialog dialog2;
        kotlin.jvm.internal.o.g(dialog, "dialog");
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138179d;
        Dialog dialog3 = luckyMoneyNewPrepareUI.f137588s;
        if (dialog3 != null) {
            boolean z16 = false;
            if (dialog3 != null && dialog3.isShowing()) {
                z16 = true;
            }
            if (z16 && (dialog2 = luckyMoneyNewPrepareUI.f137588s) != null) {
                dialog2.dismiss();
            }
        }
        if (luckyMoneyNewPrepareUI.getContentView().getVisibility() == 8 || luckyMoneyNewPrepareUI.getContentView().getVisibility() == 4) {
            String str = LuckyMoneyNewPrepareUI.f137548r2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "usr cancel, & visibility not visiable, so finish", null);
            luckyMoneyNewPrepareUI.finish();
        }
        luckyMoneyNewPrepareUI.forceCancel();
    }
}
