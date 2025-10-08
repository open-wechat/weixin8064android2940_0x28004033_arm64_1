package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class mb implements com.tencent.mm.wallet_core.model.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138569a;

    public mb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138569a = luckyMoneyNewPrepareUI;
    }

    @Override // com.tencent.mm.wallet_core.model.q
    public void a(int i16, String path) {
        kotlin.jvm.internal.o.g(path, "path");
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "onSceneEnd() scene:NetScenePrepareLuckyMoney JumpRemind:onNext()", null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        boolean z17 = i16 == 2;
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138569a;
        if (z17 && com.tencent.mm.sdk.platformtools.x8.D0(path, "requestwxhb")) {
            luckyMoneyNewPrepareUI.U6(1);
            return;
        }
        if (i16 == 1) {
            ((cr.a) ((dr.c0) bv4.n0.c(dr.c0.class))).getClass();
            c01.b.c(luckyMoneyNewPrepareUI, path, 0, true);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.q
    public void onCancel() {
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "onSceneEnd() scene:NetScenePrepareLuckyMoney JumpRemind:onCancel()", null);
    }
}
