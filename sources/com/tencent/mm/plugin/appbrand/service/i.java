package com.tencent.mm.plugin.appbrand.service;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes8.dex */
public abstract class i {
    public static final void a(String appId, WxaPkgWrappingInfo appPkgHolder, String[] scriptFilePaths, Runnable runnable) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(appPkgHolder, "appPkgHolder");
        kotlin.jvm.internal.o.g(scriptFilePaths, "scriptFilePaths");
        String str = com.tencent.mm.sdk.platformtools.a3.m() ? com.tencent.mm.app.z.f51272c : z9.f182654f;
        kotlin.jvm.internal.o.d(str);
        com.tencent.mm.ipcinvoker.f.a(str, new AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest(appId, appPkgHolder, scriptFilePaths), g.f83501d, new h(runnable));
    }
}
