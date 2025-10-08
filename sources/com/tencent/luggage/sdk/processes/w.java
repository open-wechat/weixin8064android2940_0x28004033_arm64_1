package com.tencent.luggage.sdk.processes;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;

/* loaded from: classes8.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public final String f29212a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29213b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29214c;

    public w(AppBrandInitConfig cfg, String appId, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(cfg, "cfg");
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f29212a = appId;
        this.f29213b = z16;
        this.f29214c = i16;
    }
}
