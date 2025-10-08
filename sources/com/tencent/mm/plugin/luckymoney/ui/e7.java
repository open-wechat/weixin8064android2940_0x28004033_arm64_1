package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class e7 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.luckymoney.model.u4 f138208d;

    public e7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
    }

    @Override // c75.c
    public long getItemId() {
        com.tencent.mm.plugin.luckymoney.model.u4 u4Var = this.f138208d;
        return (u4Var != null ? u4Var.f136930i : null) != null ? r0.hashCode() : 0;
    }

    @Override // c75.c
    public int h() {
        return 2;
    }
}
