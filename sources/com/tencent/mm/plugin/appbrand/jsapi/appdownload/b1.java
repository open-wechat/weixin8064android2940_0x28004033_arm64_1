package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class b1 implements d1 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.ipc.r f74479a;

    /* renamed from: b */
    public final /* synthetic */ JsApiLaunchApplicationForNative$LaunchApplicationTask f74480b;

    public b1(JsApiLaunchApplicationForNative$LaunchApplicationTask jsApiLaunchApplicationForNative$LaunchApplicationTask, com.tencent.mm.plugin.appbrand.ipc.r rVar) {
        this.f74480b = jsApiLaunchApplicationForNative$LaunchApplicationTask;
        this.f74479a = rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.appdownload.d1
    public void a(boolean z16, boolean z17) {
        m2.j("MicroMsg.JsApiLaunchApplicationForNative", "onLaunchAppCallback(launchRet : %s, launchSuccess : %s)", Boolean.valueOf(z16), Boolean.valueOf(z17));
        com.tencent.mm.plugin.appbrand.ipc.r rVar = this.f74479a;
        JsApiLaunchApplicationForNative$LaunchApplicationTask jsApiLaunchApplicationForNative$LaunchApplicationTask = this.f74480b;
        if (z16) {
            jsApiLaunchApplicationForNative$LaunchApplicationTask.f74423q = true;
            ((com.tencent.mm.plugin.appbrand.ipc.o) rVar).a();
        } else {
            jsApiLaunchApplicationForNative$LaunchApplicationTask.f74423q = false;
            ((com.tencent.mm.plugin.appbrand.ipc.o) rVar).a();
        }
    }
}
