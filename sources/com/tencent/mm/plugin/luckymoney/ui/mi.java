package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class mi implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f138578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138579e;

    public mi(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI, String str) {
        this.f138579e = luckyMoneyNotHookReceiveUI;
        this.f138578d = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        com.tencent.mm.plugin.wallet_core.utils.x xVar = (com.tencent.mm.plugin.wallet_core.utils.x) obj;
        long jLongValue = ((Long) obj2).longValue();
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138579e;
        long j16 = luckyMoneyNotHookReceiveUI.A1;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (jLongValue != j16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNotHookReceiveUI", "unexpected halfpage callback", null);
        } else {
            luckyMoneyNotHookReceiveUI.A1 = 0L;
            if (xVar == com.tencent.mm.plugin.wallet_core.utils.x.f170962f) {
                luckyMoneyNotHookReceiveUI.showLoading();
                luckyMoneyNotHookReceiveUI.M6(this.f138578d);
            } else {
                luckyMoneyNotHookReceiveUI.finish();
            }
        }
        return f0Var;
    }
}
