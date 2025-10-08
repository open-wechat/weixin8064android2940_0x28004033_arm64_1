package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class ea implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138211d;

    public ea(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138211d = luckyMoneyNewPrepareUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Dialog dialog2;
        kotlin.jvm.internal.o.g(dialog, "dialog");
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[doPrepareBtnClick] coperationTipDialogNoTransparent onCancel()", null);
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138211d;
        boolean z16 = false;
        luckyMoneyNewPrepareUI.f137576n2 = false;
        luckyMoneyNewPrepareUI.f137574m2 = false;
        Dialog dialog3 = luckyMoneyNewPrepareUI.f137592u;
        if (dialog3 != null) {
            if (dialog3 != null && dialog3.isShowing()) {
                z16 = true;
            }
            if (z16 && (dialog2 = luckyMoneyNewPrepareUI.f137592u) != null) {
                dialog2.dismiss();
            }
        }
        if (luckyMoneyNewPrepareUI.getContentView().getVisibility() == 8 || luckyMoneyNewPrepareUI.getContentView().getVisibility() == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "usr cancel, & visibility not visiable, so finish", null);
            luckyMoneyNewPrepareUI.finish();
        }
        luckyMoneyNewPrepareUI.forceCancel();
    }
}
