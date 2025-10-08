package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class a6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f70566d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(boolean z16) {
        super(0);
        this.f70566d = z16;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zE = new AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent().e();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent", "callback handled:" + zE, null);
        if (!zE && l.c() == 0 && this.f70566d) {
            com.tencent.mm.plugin.appbrand.app.l0.c(com.tencent.mm.plugin.appbrand.app.p0.NO_RUNTIMES_LEFT);
        }
        return oh5.f0.f319900a;
    }
}
