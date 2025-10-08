package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes3.dex */
public final class t9 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v9 f138832a;

    public t9(v9 v9Var) {
        this.f138832a = v9Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doShowUpRightCornerLiteApp] OpenLiteApp failed", null);
        ((rd5.t0) rd5.t0.f344539d).B(new s9(this.f138832a));
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doShowUpRightCornerLiteApp] OpenLiteApp success", null);
    }
}
