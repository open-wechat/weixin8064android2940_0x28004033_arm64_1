package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class r implements DialogInterface.OnClickListener {
    public r(LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiDetailUI", "RealnameGuideHelper dialog click cancel", null);
    }
}
