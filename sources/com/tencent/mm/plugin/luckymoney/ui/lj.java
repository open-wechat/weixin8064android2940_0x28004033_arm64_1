package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class lj extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc3.m f138531d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138532e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI, xc3.m mVar) {
        super(false);
        this.f138532e = luckyMoneyNotHookReceiveUI;
        this.f138531d = mVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        i13.j.f266223a.a(4);
        d73.g gVar = (d73.g) ((mq4.r) bv4.n0.c(mq4.r.class));
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138532e;
        gVar.ma(luckyMoneyNotHookReceiveUI, 10, 3);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int i16 = luckyMoneyNotHookReceiveUI.f137828x1.f137018y;
        g0Var.c(11701, 5, Integer.valueOf(i16 == 1 ? 1 : i16 == 0 ? 2 : 0), Integer.valueOf(luckyMoneyNotHookReceiveUI.O6()), 0, 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "open btn click! mLiveId[%s]", luckyMoneyNotHookReceiveUI.f137813q1);
        xc3.m mVar = this.f138531d;
        mVar.onClick(view);
        if (mVar.f422354i) {
            yo3.l.INSTANCE.Oa(540999719, mVar.f422352g, true);
        }
        luckyMoneyNotHookReceiveUI.f137809p.setClickable(false);
        luckyMoneyNotHookReceiveUI.U6(yc2.l4.f434088h, true);
        luckyMoneyNotHookReceiveUI.M6("");
    }
}
