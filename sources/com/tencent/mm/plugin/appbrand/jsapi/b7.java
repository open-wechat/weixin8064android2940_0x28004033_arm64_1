package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes15.dex */
public class b7 implements d7 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.ipc.r f75363a;

    /* renamed from: b */
    public final /* synthetic */ JsApiLaunchApplication$LaunchApplicationTask f75364b;

    public b7(JsApiLaunchApplication$LaunchApplicationTask jsApiLaunchApplication$LaunchApplicationTask, com.tencent.mm.plugin.appbrand.ipc.r rVar) {
        this.f75364b = jsApiLaunchApplication$LaunchApplicationTask;
        this.f75363a = rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.d7
    public void a(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "onLaunchAppCallback(launchRet : %s, launchSuccess : %s)", Boolean.valueOf(z16), Boolean.valueOf(z17));
        com.tencent.mm.plugin.appbrand.ipc.r rVar = this.f75363a;
        JsApiLaunchApplication$LaunchApplicationTask jsApiLaunchApplication$LaunchApplicationTask = this.f75364b;
        if (z16) {
            jsApiLaunchApplication$LaunchApplicationTask.f74120q = true;
            ((com.tencent.mm.plugin.appbrand.ipc.o) rVar).a();
        } else {
            jsApiLaunchApplication$LaunchApplicationTask.f74120q = false;
            ((com.tencent.mm.plugin.appbrand.ipc.o) rVar).a();
        }
    }
}
