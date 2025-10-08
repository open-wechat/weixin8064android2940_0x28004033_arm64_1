package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes10.dex */
public class ih implements com.tencent.mm.wallet_core.model.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138408a;

    public ih(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138408a = luckyMoneyNewYearSendUIV2;
    }

    @Override // com.tencent.mm.wallet_core.model.q
    public void a(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onSceneEnd() scene:NetScenePrepareNewYearLuckyMoney JumpRemind:onNext()", null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        boolean z17 = i16 == 2;
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138408a;
        if (z17 && com.tencent.mm.sdk.platformtools.x8.D0(str, "requestwxhb")) {
            int i17 = LuckyMoneyNewYearSendUIV2.E2;
            luckyMoneyNewYearSendUIV2.R6(1);
            return;
        }
        if (i16 == 1) {
            dr.c0 c0Var = (dr.c0) bv4.n0.c(dr.c0.class);
            AppCompatActivity context = luckyMoneyNewYearSendUIV2.getContext();
            ((cr.a) c0Var).getClass();
            c01.b.c(context, str, 0, true);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.q
    public void onCancel() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onSceneEnd() scene:NetScenePrepareNewYearLuckyMoney JumpRemind:onCancel()", null);
    }
}
