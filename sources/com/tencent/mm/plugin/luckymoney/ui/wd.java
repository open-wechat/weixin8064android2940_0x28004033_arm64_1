package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class wd implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138987d;

    public wd(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138987d = luckyMoneyNewReceiveUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "[onSceneEnd] WalletConstantsNetwork.ErrCode.ERR_SAME_IDENTITY_OPEN_LUCKY_MONEY\uff1aclick AlertDialog", null);
        this.f138987d.finish();
    }
}
