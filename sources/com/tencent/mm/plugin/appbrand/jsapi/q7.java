package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes15.dex */
public class q7 implements s7 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.ipc.r f77967a;

    /* renamed from: b */
    public final /* synthetic */ JsApiLaunchApplicationDirectly$LaunchApplicationTask f77968b;

    public q7(JsApiLaunchApplicationDirectly$LaunchApplicationTask jsApiLaunchApplicationDirectly$LaunchApplicationTask, com.tencent.mm.plugin.appbrand.ipc.r rVar) {
        this.f77968b = jsApiLaunchApplicationDirectly$LaunchApplicationTask;
        this.f77967a = rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.s7
    public void a(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "onLaunchAppCallback(launchRet : %s, launchSuccess : %s)", Boolean.valueOf(z16), Boolean.valueOf(z17));
        com.tencent.mm.plugin.appbrand.ipc.r rVar = this.f77967a;
        JsApiLaunchApplicationDirectly$LaunchApplicationTask jsApiLaunchApplicationDirectly$LaunchApplicationTask = this.f77968b;
        if (z16) {
            jsApiLaunchApplicationDirectly$LaunchApplicationTask.f74142q = true;
            ((com.tencent.mm.plugin.appbrand.ipc.o) rVar).a();
        } else {
            jsApiLaunchApplicationDirectly$LaunchApplicationTask.f74142q = false;
            ((com.tencent.mm.plugin.appbrand.ipc.o) rVar).a();
        }
    }
}
