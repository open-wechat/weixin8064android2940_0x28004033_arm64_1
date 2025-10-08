package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class zf implements com.tencent.mm.wallet_core.model.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f139102a;

    public zf(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        this.f139102a = luckyMoneyNewYearSendUI;
    }

    @Override // com.tencent.mm.wallet_core.model.q
    public void a(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "onSceneEnd() scene:NetScenePrepareNewYearLuckyMoney JumpRemind:onNext()", null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        boolean z17 = i16 == 2;
        LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI = this.f139102a;
        if (z17 && com.tencent.mm.sdk.platformtools.x8.D0(str, "requestwxhb")) {
            int i17 = LuckyMoneyNewYearSendUI.f137692z1;
            luckyMoneyNewYearSendUI.N6(1);
        } else {
            if (i16 == 1) {
                ((cr.a) ((dr.c0) bv4.n0.c(dr.c0.class))).getClass();
                c01.b.c(luckyMoneyNewYearSendUI, str, 0, true);
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.model.q
    public void onCancel() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "onSceneEnd() scene:NetScenePrepareNewYearLuckyMoney JumpRemind:onCancel()", null);
    }
}
