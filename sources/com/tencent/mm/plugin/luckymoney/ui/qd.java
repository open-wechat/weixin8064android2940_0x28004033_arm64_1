package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class qd implements nt0.y7 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138721a;

    public qd(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138721a = luckyMoneyNewReceiveUI;
    }

    @Override // nt0.y7
    public final void a(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyParseHelper", "getContact suc, user: %s", str);
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).D(new pd(this.f138721a));
        }
    }
}
