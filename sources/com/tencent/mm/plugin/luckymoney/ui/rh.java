package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class rh implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138761d;

    public rh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138761d = luckyMoneyNewYearSendUIV2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f138761d.finish();
    }
}
