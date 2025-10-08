package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class db implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rf4.a f138180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138181e;

    public db(rf4.a aVar, LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138180d = aVar;
        this.f138181e = luckyMoneyNewPrepareUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialog, int i16) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        rf4.a aVar = this.f138180d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "goto h5: %s", aVar.f344969d);
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138181e;
        com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyNewPrepareUI.getContext(), aVar.f344969d, false);
        luckyMoneyNewPrepareUI.f137578o2 = false;
    }
}
