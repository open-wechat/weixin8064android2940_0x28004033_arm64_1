package com.tencent.mm.plugin.luckymoney.ui;

import wq4.ct3;
import wq4.ed3;
import wq4.la5;

/* loaded from: classes10.dex */
public final class r3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ed3 f138740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a4 f138741f;

    public r3(LuckyMoneyDetailUI luckyMoneyDetailUI, ed3 ed3Var, a4 a4Var) {
        this.f138739d = luckyMoneyDetailUI;
        this.f138740e = ed3Var;
        this.f138741f = a4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138739d;
        if (!(luckyMoneyDetailUI != null && luckyMoneyDetailUI.isFinishing())) {
            if (!(luckyMoneyDetailUI != null && luckyMoneyDetailUI.isDestroyed())) {
                ed3 ed3Var = this.f138740e;
                if (ed3Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doGetExtraInfoCgi] response == null", null);
                    return;
                }
                la5 la5Var = ed3Var.f398111d;
                if (la5Var != null) {
                    a4 a4Var = this.f138741f;
                    LuckyMoneyDetailUI luckyMoneyDetailUI2 = this.f138739d;
                    la5Var.G = ed3Var.f398112e;
                    ct3 ct3Var = la5Var.E;
                    if (ct3Var != null) {
                        a4Var.C3(ct3Var.f396754d, ct3Var.f396755e, ct3Var.f396756f, la5Var.f403907x, la5Var.f403900q, luckyMoneyDetailUI2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doGetExtraInfoCgi] is finishing or destory", null);
    }
}
