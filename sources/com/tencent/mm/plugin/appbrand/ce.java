package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class ce extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ee f72753d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(ee eeVar) {
        super(0);
        this.f72753d = eeVar;
    }

    @Override // di5.a
    public Object invoke() {
        ee eeVar = this.f72753d;
        w0 w0VarD = x0.d(eeVar.f73591a.f70470m);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeLaunchSessionPlugin", "runtimeDidPause appId:" + eeVar.f73591a.f70470m + ", pauseType:" + w0VarD, null);
        eeVar.f73593c = w0VarD;
        return oh5.f0.f319900a;
    }
}
