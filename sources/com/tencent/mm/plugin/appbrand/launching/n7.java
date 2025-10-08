package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;

/* loaded from: classes8.dex */
public final class n7 implements w4 {

    /* renamed from: a, reason: collision with root package name */
    public final String f79932a;

    /* renamed from: b, reason: collision with root package name */
    public final String f79933b;

    public n7(String remoteProcessName, String appId) {
        kotlin.jvm.internal.o.g(remoteProcessName, "remoteProcessName");
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f79932a = remoteProcessName;
        this.f79933b = appId;
    }

    public void b(b71.j state, int i16, String str, String str2, String str3, WxaPkgWrappingInfo wxaPkgWrappingInfo) {
        kotlin.jvm.internal.o.g(state, "state");
        StringBuilder sb6 = new StringBuilder("notify(appId:");
        sb6.append(this.f79933b);
        sb6.append(", process:");
        String str4 = this.f79932a;
        sb6.append(str4);
        sb6.append(", state:");
        sb6.append(state);
        sb6.append(", passThroughInfo:");
        sb6.append(str2);
        sb6.append(", stablePassThroughInfo:");
        sb6.append(str3);
        sb6.append(')');
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.IPCUpdateStateNotifier", sb6.toString(), null);
        com.tencent.mm.ipcinvoker.f.a(str4, new IPCUpdateStateNotifier$UpdateStateArgsParcelized(this.f79933b, i16, str, state, str2, str3, wxaPkgWrappingInfo), m7.f79908d, null);
    }
}
