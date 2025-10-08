package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.luggage.sdk.processes.LuggageServiceType;

/* loaded from: classes8.dex */
public final class ve extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ve f78602d = new ve();

    public ve() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrivateJSApiPreloadMiniProgramEnv", "IPC_PreloadNextGame.invoke()", null);
        com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().O(LuggageServiceType.f29143f, com.tencent.mm.plugin.appbrand.service.r5.f83594r);
        return oh5.f0.f319900a;
    }
}
