package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class ki implements com.tencent.mm.wallet_core.model.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.s5 f138489a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138490b;

    public ki(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI, com.tencent.mm.plugin.luckymoney.model.s5 s5Var) {
        this.f138490b = luckyMoneyNotHookReceiveUI;
        this.f138489a = s5Var;
    }

    @Override // com.tencent.mm.wallet_core.model.p
    public void a() {
        int i16 = LuckyMoneyNotHookReceiveUI.F1;
        this.f138490b.P6(this.f138489a);
    }
}
