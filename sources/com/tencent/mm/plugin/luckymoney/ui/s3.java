package com.tencent.mm.plugin.luckymoney.ui;

import wq4.ed3;

/* loaded from: classes10.dex */
public final class s3 implements com.tencent.mm.wallet_core.model.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138785a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a4 f138786b;

    public s3(LuckyMoneyDetailUI luckyMoneyDetailUI, a4 a4Var) {
        this.f138785a = luckyMoneyDetailUI;
        this.f138786b = a4Var;
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void b(Object obj, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doGetExtraInfoCgi] errorCode: " + i16 + ", errorType:" + i17, null);
        ((rd5.t0) rd5.t0.f344539d).B(new r3(this.f138785a, (ed3) obj, this.f138786b));
    }
}
