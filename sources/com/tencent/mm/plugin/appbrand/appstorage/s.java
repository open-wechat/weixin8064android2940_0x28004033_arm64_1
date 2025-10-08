package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.plugin.appbrand.app.h9;

/* loaded from: classes8.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f71910a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile boolean f71911b = false;

    /* renamed from: c, reason: collision with root package name */
    public static volatile int f71912c = 1;

    static {
        s sVar = new s();
        f71910a = sVar;
        sVar.b();
    }

    public final synchronized boolean a() {
        h9.aa().getClass();
        h9.Ra();
        return f71912c == 2;
    }

    public final synchronized void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransferABTest", "[load]", null);
        f71911b = true;
        f71912c = 3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransferABTest", "[load] isNeedTransfer=" + f71911b + "  phases=" + f71912c, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageTransferABTest", "[load] isPerformanceReportOn=false", null);
    }
}
