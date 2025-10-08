package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes.dex */
public final class bd implements i13.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cd f138110a;

    public bd(cd cdVar) {
        this.f138110a = cdVar;
    }

    @Override // i13.e
    public final void onComplete(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUISkinUIC", "[doSourceStyle] load thumbView result : " + z16, null);
        ((rd5.t0) rd5.t0.f344539d).B(new ad(z16, this.f138110a));
    }
}
