package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;

/* loaded from: classes8.dex */
public final class n extends com.tencent.luggage.sdk.processes.s {

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.luggage.sdk.launching.p f83889i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f83890j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f83891k;

    /* renamed from: l, reason: collision with root package name */
    public long f83892l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f83893m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f83894n;

    /* renamed from: o, reason: collision with root package name */
    public ICommLibReader f83895o;

    /* JADX WARN: Illegal instructions before constructor call */
    public n(String appId, int i16, com.tencent.luggage.sdk.processes.t status, AppBrandInitConfig initConfig, boolean z16, com.tencent.luggage.sdk.launching.p pVar, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        boolean z18 = (i17 & 16) != 0 ? false : z16;
        com.tencent.luggage.sdk.launching.p startMode = (i17 & 32) != 0 ? com.tencent.luggage.sdk.launching.p.LEGACY : pVar;
        boolean z19 = (i17 & 64) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        kotlin.jvm.internal.o.g(startMode, "startMode");
        super(appId, i16, status, initConfig, z18, false, 32, null);
        this.f83889i = startMode;
        this.f83890j = z19;
    }
}
