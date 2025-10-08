package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class ae implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ee f70633d;

    public ae(ee eeVar) {
        this.f70633d = eeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ee eeVar = this.f70633d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeLaunchSessionPlugin", "didFinishColdLaunch appId:" + eeVar.f73591a.f70470m + ", sessionId:" + eeVar.f73591a.a0().f28806v, null);
        String str = eeVar.f73591a.a0().f28806v;
        kotlin.jvm.internal.o.f(str, "getVisitingSessionId(...)");
        eeVar.f73592b = str;
    }
}
