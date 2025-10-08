package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class q1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138700d;

    public q1(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138700d = luckyMoneyDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "RealnameGuideHelper dialog click cancel", null);
        super/*com.tencent.mm.ui.MMActivity*/.finish();
    }
}
