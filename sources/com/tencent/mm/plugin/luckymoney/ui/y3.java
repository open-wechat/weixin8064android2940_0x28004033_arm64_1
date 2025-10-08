package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes3.dex */
public final class y3 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a4 f139048a;

    public y3(a4 a4Var) {
        this.f139048a = a4Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doShowUpRightCornerLiteApp] OpenLiteApp failed", null);
        ((rd5.t0) rd5.t0.f344539d).B(new x3(this.f139048a));
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doShowUpRightCornerLiteApp] OpenLiteApp success", null);
    }
}
