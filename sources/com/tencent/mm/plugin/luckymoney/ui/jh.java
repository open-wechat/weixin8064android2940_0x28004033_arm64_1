package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class jh implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f138439d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138440e;

    public jh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2, com.tencent.mm.modelbase.n1 n1Var) {
        this.f138440e = luckyMoneyNewYearSendUIV2;
        this.f138439d = n1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (com.tencent.mm.plugin.luckymoney.model.u5.N(this.f138439d)) {
            this.f138440e.finish();
        }
    }
}
