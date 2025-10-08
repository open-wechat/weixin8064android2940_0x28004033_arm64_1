package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.IPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class x7 implements i6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f80510a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f80511b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f80512c;

    public x7(String str, AtomicInteger atomicInteger, AtomicReference atomicReference) {
        this.f80510a = str;
        this.f80511b = atomicInteger;
        this.f80512c = atomicReference;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.i6
    public void a(m6 request, int i16, String str) {
        kotlin.jvm.internal.o.g(request, "request");
        h0 h0Var = AppBrandPluginUpdateStatusChangeIPCMessage.f79484n;
        String instanceId = this.f80510a;
        kotlin.jvm.internal.o.f(instanceId, "$instanceId");
        h0Var.a(instanceId, b71.j.UPDATING, request.f79900d, i16, str);
        this.f80511b.set(i16);
        this.f80512c.set(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.i6
    public void d(m6 request, n6 response) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(response, "response");
        IPkgInfo iPkgInfo = response.f79930a;
        kotlin.jvm.internal.o.e(iPkgInfo, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo");
        WxaPluginPkgInfo wxaPluginPkgInfo = (WxaPluginPkgInfo) iPkgInfo;
        h0 h0Var = AppBrandPluginUpdateStatusChangeIPCMessage.f79484n;
        String instanceId = this.f80510a;
        kotlin.jvm.internal.o.f(instanceId, "$instanceId");
        h0Var.a(instanceId, b71.j.NO_UPDATE, request.f79900d, wxaPluginPkgInfo.version, wxaPluginPkgInfo.stringVersion);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.i6
    public void e(m6 request, n6 response) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(response, "response");
        IPkgInfo iPkgInfo = response.f79930a;
        kotlin.jvm.internal.o.e(iPkgInfo, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo");
        WxaPluginPkgInfo wxaPluginPkgInfo = (WxaPluginPkgInfo) iPkgInfo;
        h0 h0Var = AppBrandPluginUpdateStatusChangeIPCMessage.f79484n;
        String instanceId = this.f80510a;
        kotlin.jvm.internal.o.f(instanceId, "$instanceId");
        h0Var.a(instanceId, b71.j.UPDATE_READY, request.f79900d, wxaPluginPkgInfo.version, wxaPluginPkgInfo.stringVersion);
    }
}
