package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class v0 implements DialogInterface.OnClickListener {
    public v0(LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV2) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "click btn", null);
    }
}
