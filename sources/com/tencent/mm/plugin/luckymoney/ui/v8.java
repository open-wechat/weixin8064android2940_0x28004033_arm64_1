package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class v8 implements nt0.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138915a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138916b;

    public v8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        this.f138915a = luckyMoneyNewDetailUI;
        this.f138916b = z0Var;
    }

    @Override // nt0.y7
    public final void a(String str, boolean z16) {
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).D(new u8(this.f138915a, str, this.f138916b));
        }
    }
}
