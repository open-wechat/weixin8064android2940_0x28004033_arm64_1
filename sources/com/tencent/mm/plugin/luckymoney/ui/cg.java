package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class cg implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f138146d;

    public cg(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        this.f138146d = luckyMoneyNewYearSendUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f138146d.finish();
    }
}
