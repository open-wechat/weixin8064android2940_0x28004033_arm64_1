package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f76284a = new g();

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long a(java.lang.String r19, java.lang.String r20, com.tencent.mm.vfs.r6 r21) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.file.g.a(java.lang.String, java.lang.String, com.tencent.mm.vfs.r6):long");
    }

    public final long b(String appId, String key) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(key, "key");
        r4 r4VarB = com.tencent.mm.plugin.appbrand.app.k0.f70805a.b("AppBrandStorageQuota");
        long j16 = 0;
        if (r4VarB != null) {
            j16 = r4VarB.getLong("storage_size_" + appId + '_' + key, 0L);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandStorageUtils[mountTest]", "get saved storage size:" + j16 + " for " + appId + ',' + key, null);
        return j16;
    }

    public final void c(String appId, String key, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(key, "key");
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandStorageUtils[mountTest]", "before size: " + b(appId, key) + ", save storage size:" + j16 + " for " + appId + ',' + key, null);
        }
        r4 r4VarB = com.tencent.mm.plugin.appbrand.app.k0.f70805a.b("AppBrandStorageQuota");
        if (r4VarB != null) {
            SharedPreferences.Editor editorPutLong = r4VarB.putLong("storage_size_" + appId + '_' + key, j16);
            if (editorPutLong != null) {
                editorPutLong.apply();
            }
        }
    }
}
