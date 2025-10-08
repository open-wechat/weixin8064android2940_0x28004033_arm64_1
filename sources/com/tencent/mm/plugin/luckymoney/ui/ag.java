package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class ag implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f138045d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f138046e;

    public ag(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f138046e = luckyMoneyNewYearSendUI;
        this.f138045d = n1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (com.tencent.mm.plugin.luckymoney.model.u5.N(this.f138045d)) {
            this.f138046e.finish();
        }
    }
}
