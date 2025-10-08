package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f71787a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final r4 f71788b = r4.H("AppBrandEncryptMMKVStorageDirtyDataFixer");

    public final void a(long j16, String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        f71788b.putBoolean(Long.valueOf(j16).longValue() + '#' + appId + "#is_dirty", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptMMKVStorageDirtyDataFixer", "[unmarkDirty] uin[" + j16 + "] appId[" + appId + ']', null);
    }
}
