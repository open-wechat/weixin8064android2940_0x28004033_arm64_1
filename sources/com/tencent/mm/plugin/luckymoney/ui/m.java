package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class m implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBeforeDetailUI f138551d;

    public m(LuckyMoneyBeforeDetailUI luckyMoneyBeforeDetailUI) {
        this.f138551d = luckyMoneyBeforeDetailUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.modelbase.i iVar;
        LuckyMoneyBeforeDetailUI luckyMoneyBeforeDetailUI = this.f138551d;
        Dialog dialog = luckyMoneyBeforeDetailUI.f137288h;
        if (dialog != null && dialog.isShowing()) {
            luckyMoneyBeforeDetailUI.f137288h.dismiss();
        }
        luckyMoneyBeforeDetailUI.forceCancel();
        e23.b bVar = luckyMoneyBeforeDetailUI.f137293p;
        if (bVar != null && (iVar = bVar.f200528c) != null) {
            iVar.e();
        }
        if (luckyMoneyBeforeDetailUI.getContentView().getVisibility() == 8 || luckyMoneyBeforeDetailUI.getContentView().getVisibility() == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBeforeDetailUI", "user cancel & finish", null);
            luckyMoneyBeforeDetailUI.finish();
        }
    }
}
