package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class s7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138794d;

    public s7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138794d = luckyMoneyNewDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "RealnameGuideHelper dialog click cancel", null);
        super/*com.tencent.mm.ui.MMActivity*/.finish();
    }
}
