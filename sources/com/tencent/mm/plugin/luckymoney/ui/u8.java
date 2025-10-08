package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;
import java.util.HashSet;

/* loaded from: classes10.dex */
public final class u8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f138874e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138875f;

    public u8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, String str, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        this.f138873d = luckyMoneyNewDetailUI;
        this.f138874e = str;
        this.f138875f = z0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138873d;
        ((HashSet) luckyMoneyNewDetailUI.f137505l2).remove(this.f138874e);
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = this.f138875f;
        String str = z0Var.Q;
        ((o53.a) u0Var).getClass();
        z0Var.f137026i = nt0.x1.c(str);
        com.tencent.mm.plugin.luckymoney.model.z4.E(luckyMoneyNewDetailUI.getContext(), luckyMoneyNewDetailUI.f137512p, luckyMoneyNewDetailUI.getString(R.string.god, z0Var.f137026i));
    }
}
