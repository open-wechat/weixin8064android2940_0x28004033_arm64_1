package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class j0 {

    /* renamed from: a */
    public static final j0 f71838a = new j0();

    /* renamed from: b */
    public static final HashMap f71839b = new HashMap();

    /* renamed from: c */
    public static final Map f71840c = new LinkedHashMap();

    /* JADX WARN: Removed duplicated region for block: B:48:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r22, long r23, long r25, long r27) {
        /*
            r21 = this;
            r1 = r22
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.o.g(r1, r0)
            r0 = 1
            com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime r2 = com.tencent.mm.plugin.appbrand.report.quality.c.b(r1, r0)
            r3 = 0
            if (r2 == 0) goto L11
            r9 = r0
            goto L12
        L11:
            r9 = r3
        L12:
            com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC r4 = com.tencent.mm.plugin.appbrand.l.e(r22)
            r5 = 0
            if (r4 == 0) goto L21
            com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo r4 = r4.f258277r
            if (r4 == 0) goto L21
            int r4 = r4.pkgVersion
            goto L25
        L21:
            if (r2 == 0) goto L28
            int r4 = r2.f83047i
        L25:
            long r7 = (long) r4
            r10 = r7
            goto L29
        L28:
            r10 = r5
        L29:
            if (r2 == 0) goto L2f
            int r4 = r2.f83044f
            r12 = r4
            goto L30
        L2f:
            r12 = r3
        L30:
            if (r2 == 0) goto L37
            int r2 = r2.f83045g
            long r4 = (long) r2
            r13 = r4
            goto L38
        L37:
            r13 = r5
        L38:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "start check: appId["
            r2.<init>(r4)
            r2.append(r1)
            java.lang.String r4 = "] minTemp["
            r2.append(r4)
            r4 = r23
            r2.append(r4)
            java.lang.String r6 = "] maxTemp["
            r2.append(r6)
            r6 = r25
            r2.append(r6)
            java.lang.String r8 = "] maxTotal["
            r2.append(r8)
            r6 = r27
            r2.append(r6)
            java.lang.String r8 = "] "
            r2.append(r8)
            r2.append(r9)
            r8 = 32
            r2.append(r8)
            r2.append(r13)
            r2.append(r8)
            r2.append(r12)
            r2.append(r8)
            r2.append(r10)
            java.lang.String r2 = r2.toString()
            java.lang.String r8 = "MicroMsg.AppBrandStorageQuotaManager"
            r15 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r8, r2, r15)
            com.tencent.mm.plugin.appbrand.k6 r2 = com.tencent.mm.plugin.appbrand.l.b(r22)
            if (r2 == 0) goto L97
            com.tencent.mm.plugin.appbrand.jsapi.file.f2 r2 = r2.Z()
            if (r2 == 0) goto L97
            com.tencent.mm.plugin.appbrand.appstorage.w1 r2 = r2.getStorageSpaceStatistics()
            goto L98
        L97:
            r2 = r15
        L98:
            if (r2 == 0) goto L9d
            r16 = r0
            goto L9f
        L9d:
            r16 = r3
        L9f:
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.z9.f182649a
            com.tencent.mm.plugin.appbrand.appstorage.AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams r2 = new com.tencent.mm.plugin.appbrand.appstorage.AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams
            java.util.HashMap r17 = com.tencent.mm.plugin.appbrand.appstorage.j0.f71839b
            java.util.Map r18 = com.tencent.mm.plugin.appbrand.appstorage.j0.f71840c
            r0 = r2
            r1 = r22
            r19 = r2
            r2 = r23
            r4 = r25
            r6 = r27
            r20 = r8
            r8 = r17
            r15 = r16
            r16 = r18
            r0.<init>(r1, r2, r4, r6, r8, r9, r10, r12, r13, r15, r16)
            java.lang.Class<com.tencent.mm.plugin.appbrand.appstorage.i0> r0 = com.tencent.mm.plugin.appbrand.appstorage.i0.class
            r2 = r19
            r1 = r20
            r3 = 0
            com.tencent.mm.ipcinvoker.extension.l.a(r1, r2, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appstorage.j0.a(java.lang.String, long, long, long):void");
    }

    public final boolean b(String appId, String key) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(key, "key");
        r4 r4VarB = com.tencent.mm.plugin.appbrand.app.k0.f70805a.b("AppBrandStorageQuota");
        if (r4VarB == null) {
            return false;
        }
        return r4VarB.f("storage_size_" + appId + '_' + key);
    }

    public final void c(String str, String key) {
        kotlin.jvm.internal.o.g(key, "key");
        if (str == null) {
            return;
        }
        Map map = f71840c;
        if (((List) ((LinkedHashMap) map).get(str)) == null) {
            map.put(str, new ArrayList());
        }
        List list = (List) ((LinkedHashMap) map).get(str);
        if (list != null) {
            list.add(key);
        }
    }

    public final void d(String key, String path) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(path, "path");
        if (key.length() == 0) {
            return;
        }
        if (path.length() == 0) {
            return;
        }
        f71839b.put(key, path);
    }
}
