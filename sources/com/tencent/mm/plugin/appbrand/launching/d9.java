package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class d9 {

    /* renamed from: a, reason: collision with root package name */
    public static final d9 f79677a = new d9();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f79678b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f79679c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f79680d = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(java.lang.String r16, int r17, h21.b5 r18, com.tencent.mm.plugin.appbrand.launching.v8 r19) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.d9.a(java.lang.String, int, h21.b5, com.tencent.mm.plugin.appbrand.launching.v8):boolean");
    }

    public static final boolean b(String str, String str2) {
        y8 x8Var;
        if (str2 == null || str2.length() == 0) {
            if (str == null || str.length() == 0) {
                return false;
            }
            x8Var = new x8(str);
        } else {
            x8Var = new w8(str2);
        }
        ConcurrentHashMap concurrentHashMap = f79680d;
        boolean zContains = concurrentHashMap.contains(x8Var);
        d9 d9Var = f79677a;
        if (zContains) {
            WxaAttributes$WxaDynamicInfo$Setting wxaAttributes$WxaDynamicInfo$SettingD = d9Var.d(x8Var, "[UpdateNewWxaAttrsFailure]", true);
            if (wxaAttributes$WxaDynamicInfo$SettingD == null) {
                return false;
            }
            long j16 = wxaAttributes$WxaDynamicInfo$SettingD.L;
            Long l16 = (Long) concurrentHashMap.remove(x8Var);
            if (l16 == null) {
                l16 = 0L;
            }
            long jLongValue = l16.longValue();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (System.currentTimeMillis() - jLongValue <= j16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchTimeoutFallbackBackupWxaAttrUtils", "checkIfUseBackupWxaAttrsForLaunchDirectly by [UpdateNewWxaAttrsFailure] interval[" + j16 + "ms] lastFailureTimestamp[" + jLongValue + "] key[" + x8Var + ']', null);
                return true;
            }
        }
        WxaAttributes$WxaDynamicInfo$Setting wxaAttributes$WxaDynamicInfo$SettingD2 = d9Var.d(x8Var, "[MissedAppPkgFailure]", false);
        if (wxaAttributes$WxaDynamicInfo$SettingD2 == null) {
            return false;
        }
        long j17 = wxaAttributes$WxaDynamicInfo$SettingD2.L;
        Long l17 = (Long) f79679c.remove(x8Var);
        if (l17 == null) {
            l17 = 0L;
        }
        long jLongValue2 = l17.longValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchTimeoutFallbackBackupWxaAttrUtils", "checkIfUseBackupWxaAttrsForLaunchDirectly by [MissedAppPkgFailure] interval[" + j17 + "ms] lastFailureTimestamp[" + jLongValue2 + "] key[" + x8Var + ']', null);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return System.currentTimeMillis() - jLongValue2 <= j17;
    }

    public static final void c(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchTimeoutFallbackBackupWxaAttrUtils", "clearLaunchFailedTimestamp(username:" + str + ", appId:" + str2 + ')', null);
        boolean z16 = str == null || str.length() == 0;
        ConcurrentHashMap concurrentHashMap = f79680d;
        ConcurrentHashMap concurrentHashMap2 = f79679c;
        if (!z16) {
            concurrentHashMap2.remove(new x8(str));
            concurrentHashMap.remove(new x8(str));
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        concurrentHashMap2.remove(new w8(str2));
        concurrentHashMap.remove(new w8(str2));
    }

    public static final boolean e() {
        return com.tencent.mm.plugin.appbrand.networking.h.a() != 4;
    }

    public static final void g(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchTimeoutFallbackBackupWxaAttrUtils", "removeWxaAttributesCache(username:" + str + ", appId:" + str2 + ')', null);
        boolean z16 = str == null || str.length() == 0;
        ConcurrentHashMap concurrentHashMap = f79678b;
        if (!z16) {
            concurrentHashMap.remove(new x8(str));
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        concurrentHashMap.remove(new w8(str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting d(com.tencent.mm.plugin.appbrand.launching.y8 r4, java.lang.String r5, boolean r6) {
        /*
            r3 = this;
            java.util.concurrent.ConcurrentHashMap r0 = com.tencent.mm.plugin.appbrand.launching.d9.f79678b
            java.lang.Object r0 = r0.get(r4)
            h21.b5 r0 = (h21.b5) r0
            r1 = 0
            if (r0 == 0) goto L15
            h21.u4 r0 = r0.E0()
            if (r0 == 0) goto L15
            com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting r0 = r0.f258385a
            if (r0 != 0) goto L57
        L15:
            if (r6 == 0) goto L55
            h21.s3 r6 = com.tencent.mm.plugin.appbrand.app.h9.Pa()
            if (r6 != 0) goto L1f
            r0 = r1
            goto L57
        L1f:
            boolean r0 = r4 instanceof com.tencent.mm.plugin.appbrand.launching.x8
            java.lang.String r2 = "dynamicInfo"
            if (r0 == 0) goto L33
            r0 = r4
            com.tencent.mm.plugin.appbrand.launching.x8 r0 = (com.tencent.mm.plugin.appbrand.launching.x8) r0
            java.lang.String r0 = r0.f80513a
            java.lang.String[] r2 = new java.lang.String[]{r2}
            h21.b5 r6 = r6.G1(r0, r2)
            goto L44
        L33:
            boolean r0 = r4 instanceof com.tencent.mm.plugin.appbrand.launching.w8
            if (r0 == 0) goto L4f
            r0 = r4
            com.tencent.mm.plugin.appbrand.launching.w8 r0 = (com.tencent.mm.plugin.appbrand.launching.w8) r0
            java.lang.String r0 = r0.f80426a
            java.lang.String[] r2 = new java.lang.String[]{r2}
            h21.b5 r6 = r6.v1(r0, r2)
        L44:
            if (r6 == 0) goto L55
            h21.u4 r6 = r6.E0()
            if (r6 == 0) goto L55
            com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting r6 = r6.f258385a
            goto L56
        L4f:
            oh5.j r4 = new oh5.j
            r4.<init>()
            throw r4
        L55:
            r6 = r1
        L56:
            r0 = r6
        L57:
            if (r0 == 0) goto L83
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "getDynamicSettings with key:"
            r6.<init>(r2)
            r6.append(r4)
            java.lang.String r4 = ", reason:"
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = ", get settings:"
            r6.append(r4)
            com.tencent.mm.plugin.appbrand.launching.d9 r4 = com.tencent.mm.plugin.appbrand.launching.d9.f79677a
            java.lang.String r4 = r4.f(r0)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            java.lang.String r5 = "MicroMsg.AppBrand.LaunchTimeoutFallbackBackupWxaAttrUtils"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r4, r1)
            r1 = r0
        L83:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.d9.d(com.tencent.mm.plugin.appbrand.launching.y8, java.lang.String, boolean):com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting");
    }

    public final String f(WxaAttributes$WxaDynamicInfo$Setting wxaAttributes$WxaDynamicInfo$Setting) {
        return "{OpenWxaWaitUpdateMaxMicSec:" + wxaAttributes$WxaDynamicInfo$Setting.I + ", OpenWxaWaitUpdateMaxMicSecForWeakNet:" + wxaAttributes$WxaDynamicInfo$Setting.f72987J + ", NextTryOpenWxaDisMicSec:" + wxaAttributes$WxaDynamicInfo$Setting.L + '}';
    }
}
