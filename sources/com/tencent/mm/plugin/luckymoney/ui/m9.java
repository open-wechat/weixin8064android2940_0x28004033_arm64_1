package com.tencent.mm.plugin.luckymoney.ui;

import wq4.ct3;
import wq4.ed3;
import wq4.la5;

/* loaded from: classes10.dex */
public final class m9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138565d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ed3 f138566e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v9 f138567f;

    public m9(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, ed3 ed3Var, v9 v9Var) {
        this.f138565d = luckyMoneyNewDetailUI;
        this.f138566e = ed3Var;
        this.f138567f = v9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138565d;
        if (!(luckyMoneyNewDetailUI != null && luckyMoneyNewDetailUI.isFinishing())) {
            if (!(luckyMoneyNewDetailUI != null && luckyMoneyNewDetailUI.isDestroyed())) {
                ed3 ed3Var = this.f138566e;
                if (ed3Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doGetExtraInfoCgi] response == null", null);
                    return;
                }
                la5 la5Var = ed3Var.f398111d;
                if (la5Var != null) {
                    v9 v9Var = this.f138567f;
                    LuckyMoneyNewDetailUI luckyMoneyNewDetailUI2 = this.f138565d;
                    la5Var.G = ed3Var.f398112e;
                    ct3 ct3Var = la5Var.E;
                    if (ct3Var != null) {
                        v9Var.C3(ct3Var.f396754d, ct3Var.f396755e, ct3Var.f396756f, la5Var.f403907x, la5Var.f403900q, luckyMoneyNewDetailUI2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doGetExtraInfoCgi] is finishing or destory", null);
    }
}
