package com.tencent.mm.plugin.luckymoney.ui;

import wq4.ed3;

/* loaded from: classes10.dex */
public final class n9 implements com.tencent.mm.wallet_core.model.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138598a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v9 f138599b;

    public n9(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, v9 v9Var) {
        this.f138598a = luckyMoneyNewDetailUI;
        this.f138599b = v9Var;
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void b(Object obj, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doGetExtraInfoCgi] errorCode: " + i16 + ", errorType:" + i17, null);
        ((rd5.t0) rd5.t0.f344539d).B(new m9(this.f138598a, (ed3) obj, this.f138599b));
    }
}
