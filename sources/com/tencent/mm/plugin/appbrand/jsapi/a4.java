package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class a4 {

    /* renamed from: a, reason: collision with root package name */
    public final String f74270a;

    /* renamed from: b, reason: collision with root package name */
    public final int f74271b;

    /* renamed from: c, reason: collision with root package name */
    public final List f74272c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.networking.c0 f74273d;

    /* renamed from: e, reason: collision with root package name */
    public final long f74274e;

    public a4(String hostWxaAppId, int i16, List appIds, com.tencent.mm.plugin.appbrand.networking.c0 cgiService) {
        kotlin.jvm.internal.o.g(hostWxaAppId, "hostWxaAppId");
        kotlin.jvm.internal.o.g(appIds, "appIds");
        kotlin.jvm.internal.o.g(cgiService, "cgiService");
        this.f74270a = hostWxaAppId;
        this.f74271b = i16;
        this.f74272c = appIds;
        this.f74273d = cgiService;
        this.f74274e = TimeUnit.MINUTES.toSeconds(5L);
    }
}
