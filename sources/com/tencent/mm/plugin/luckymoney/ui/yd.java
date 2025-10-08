package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class yd extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f139061d;

    /* renamed from: e */
    public final /* synthetic */ String f139062e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI, String str) {
        super(2);
        this.f139061d = luckyMoneyNewReceiveUI;
        this.f139062e = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        com.tencent.mm.plugin.wallet_core.utils.x action = (com.tencent.mm.plugin.wallet_core.utils.x) obj;
        long jLongValue = ((Number) obj2).longValue();
        kotlin.jvm.internal.o.g(action, "action");
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f139061d;
        if (jLongValue != luckyMoneyNewReceiveUI.A1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewReceiveUI", "unexpected halfpage callback", null);
        } else {
            luckyMoneyNewReceiveUI.A1 = 0L;
            if (action == com.tencent.mm.plugin.wallet_core.utils.x.f170962f) {
                luckyMoneyNewReceiveUI.showLoading();
                luckyMoneyNewReceiveUI.M6(this.f139062e);
            } else {
                luckyMoneyNewReceiveUI.finish();
            }
        }
        return oh5.f0.f319900a;
    }
}
