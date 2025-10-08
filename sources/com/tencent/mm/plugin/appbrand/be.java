package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class be extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ee f72592d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(ee eeVar) {
        super(0);
        this.f72592d = eeVar;
    }

    @Override // di5.a
    public Object invoke() {
        ee eeVar = this.f72592d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeLaunchSessionPlugin", "runtimeDidResume appId:" + eeVar.f73591a.f70470m + ", lastPauseType:" + eeVar.f73593c, null);
        return oh5.f0.f319900a;
    }
}
