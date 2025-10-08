package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class lh implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138528d;

    public lh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138528d = luckyMoneyNewYearSendUIV2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f138528d.finish();
    }
}
