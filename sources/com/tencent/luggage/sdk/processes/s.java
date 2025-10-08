package com.tencent.luggage.sdk.processes;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;

/* loaded from: classes8.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public final String f29200a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29201b;

    /* renamed from: c, reason: collision with root package name */
    public t f29202c;

    /* renamed from: d, reason: collision with root package name */
    public AppBrandInitConfig f29203d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f29204e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f29205f;

    /* renamed from: g, reason: collision with root package name */
    public final long f29206g;

    /* renamed from: h, reason: collision with root package name */
    public String f29207h;

    public s(String appId, int i16, t status, AppBrandInitConfig initConfig, boolean z16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 16) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        this.f29200a = appId;
        this.f29201b = i16;
        this.f29202c = status;
        this.f29203d = initConfig;
        this.f29204e = z16;
        this.f29205f = status == t.f29209e || status == t.f29210f;
        this.f29206g = System.currentTimeMillis();
        this.f29207h = "";
    }

    public String toString() {
        return "LuggageMiniProgramRecord(appId='" + this.f29200a + "', debugType=" + this.f29201b + ", instanceId=" + this.f29207h + ", status=" + this.f29202c + ", isPersistent=" + this.f29204e + ", preRendered=" + this.f29205f + ", startingTimestamp=" + this.f29206g + ')';
    }
}
