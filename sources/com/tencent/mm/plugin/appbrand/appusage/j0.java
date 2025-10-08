package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.db5;
import wq4.w20;

/* loaded from: classes8.dex */
public abstract class j0 {

    /* renamed from: a */
    public static int f72062a = 0;

    /* renamed from: b */
    public static int f72063b = 0;

    /* renamed from: c */
    public static int f72064c = 0;

    /* renamed from: d */
    public static String f72065d = "";

    /* renamed from: e */
    public static String f72066e = "";

    /* renamed from: f */
    public static long f72067f = -1;

    /* renamed from: g */
    public static boolean f72068g = false;

    /* renamed from: h */
    public static boolean f72069h = false;

    /* renamed from: i */
    public static Boolean f72070i = null;

    /* renamed from: j */
    public static long f72071j = -1;

    /* renamed from: k */
    public static Boolean f72072k = null;

    /* renamed from: l */
    public static long f72073l = -1;

    /* renamed from: m */
    public static final AppBrandCommonUsedTransferData f72074m = new AppBrandCommonUsedTransferData();

    /* renamed from: n */
    public static long f72075n = 0;

    /* renamed from: o */
    public static long f72076o = 0;

    public static void a(w20 w20Var) {
        if (w20Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "reset commUseConfig", null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_COMMON_USE_INFO_CONFIG_STRING, "");
            f72062a = 0;
            f72063b = 0;
            f72064c = 0;
            f72065d = "";
            Boolean bool = Boolean.FALSE;
            f72070i = bool;
            f72071j = -1L;
            f72072k = bool;
            f72073l = -1L;
            f72066e = "";
            f72067f = -1L;
            return;
        }
        f72062a = w20Var.f413085e;
        f72063b = w20Var.f413086f;
        f72064c = w20Var.f413088h;
        f72065d = w20Var.f413089i;
        f72070i = Boolean.valueOf(w20Var.f413091n);
        f72072k = Boolean.valueOf(w20Var.f413092o);
        f72073l = w20Var.f413093p;
        f72071j = w20Var.f413090m;
        f72066e = w20Var.f413094q;
        f72067f = w20Var.f413095r;
        g(w20Var);
        try {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_COMMON_USE_INFO_CONFIG_STRING, new String(pn5.a.b(w20Var.toByteArray(), false)));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "save commUseConfig", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandCommonUsedAppLogic", e16, "", new Object[0]);
        }
    }

    public static w20 b() {
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_COMMON_USE_INFO_CONFIG_STRING, "");
        if (x8.K0(str)) {
            return null;
        }
        try {
            return (w20) new w20().parseFrom(pn5.a.a(str));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandCommonUsedAppLogic", e16, "", new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wq4.ii4 c(android.content.Context r8) {
        /*
            wq4.ii4 r8 = new wq4.ii4
            r8.<init>()
            wq4.vy6 r0 = new wq4.vy6
            r0.<init>()
            r8.f401623d = r0
            boolean r0 = e()
            r1 = 0
            java.lang.String r2 = "MicroMsg.AppBrandCommonUsedAppLogic"
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L1e
            java.lang.String r0 = "canGetWifiInfo ban taskbar get ssid"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
        L1c:
            r0 = r3
            goto L62
        L1e:
            boolean r0 = nt0.b2.X()
            if (r0 == 0) goto L2a
            java.lang.String r0 = "is wechat user, not to request location"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            goto L1c
        L2a:
            java.lang.Class<h70.j> r0 = h70.j.class
            bv4.m r0 = bv4.n0.c(r0)
            h70.j r0 = (h70.j) r0
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
            g70.f r0 = (g70.f) r0
            r0.getClass()
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            boolean r0 = pp4.u.d(r5, r0, r3)
            if (r0 != 0) goto L47
            java.lang.String r0 = "ACCESS_FINE_LOCATION permission not grant"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            goto L1c
        L47:
            java.lang.Class<yt4.n0> r0 = yt4.n0.class
            bv4.m r0 = bv4.n0.c(r0)
            yt4.n0 r0 = (yt4.n0) r0
            yt4.h0 r5 = yt4.h0.LOCAION
            yt4.g0 r6 = yt4.g0.B
            yt4.e1 r0 = (yt4.e1) r0
            boolean r0 = r0.sa(r5, r6)
            if (r0 != 0) goto L61
            java.lang.String r0 = "location permission not grant from SettingPermissionView for WIFI_INFO"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            goto L1c
        L61:
            r0 = r4
        L62:
            if (r0 != 0) goto L6a
            java.lang.String r0 = "canGetWifiInfo fail"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r1)
            return r8
        L6a:
            com.tencent.mm.sdk.platformtools.i0 r0 = com.tencent.mm.sdk.platformtools.v0.f182545a     // Catch: java.lang.Exception -> Lca
            java.lang.String r5 = r0.f(r3)     // Catch: java.lang.Exception -> Lca
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Exception -> Lca
            java.lang.String r6 = ""
            if (r5 != 0) goto L77
            r5 = r6
        L77:
            java.lang.String r0 = r0.j(r3)     // Catch: java.lang.Exception -> Lca
            if (r0 != 0) goto L7e
            goto L7f
        L7e:
            r6 = r0
        L7f:
            wq4.vy6 r0 = r8.f401623d     // Catch: java.lang.Exception -> Lca
            java.lang.String r7 = rj.r.b(r5)     // Catch: java.lang.Exception -> Lca
            r0.f412970e = r7     // Catch: java.lang.Exception -> Lca
            int r0 = r6.length()     // Catch: java.lang.Exception -> Lca
            if (r0 <= r4) goto La9
            char r0 = r6.charAt(r3)     // Catch: java.lang.Exception -> Lca
            r7 = 34
            if (r0 != r7) goto La9
            int r0 = r6.length()     // Catch: java.lang.Exception -> Lca
            int r0 = r0 - r4
            char r0 = r6.charAt(r0)     // Catch: java.lang.Exception -> Lca
            if (r0 != r7) goto La9
            int r0 = r6.length()     // Catch: java.lang.Exception -> Lca
            int r0 = r0 - r4
            java.lang.String r6 = r6.substring(r4, r0)     // Catch: java.lang.Exception -> Lca
        La9:
            wq4.vy6 r0 = r8.f401623d     // Catch: java.lang.Exception -> Lca
            java.lang.String r7 = rj.r.b(r6)     // Catch: java.lang.Exception -> Lca
            r0.f412969d = r7     // Catch: java.lang.Exception -> Lca
            java.lang.String r0 = "getNetworkInfo bssid:%s, ssid:%s\uff0c bssid_hash\uff1a%s, ssid_hash:%s"
            r7 = 4
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Exception -> Lca
            r7[r3] = r5     // Catch: java.lang.Exception -> Lca
            r7[r4] = r6     // Catch: java.lang.Exception -> Lca
            wq4.vy6 r3 = r8.f401623d     // Catch: java.lang.Exception -> Lca
            java.lang.String r4 = r3.f412970e     // Catch: java.lang.Exception -> Lca
            r5 = 2
            r7[r5] = r4     // Catch: java.lang.Exception -> Lca
            java.lang.String r3 = r3.f412969d     // Catch: java.lang.Exception -> Lca
            r4 = 3
            r7[r4] = r3     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r7)     // Catch: java.lang.Exception -> Lca
            goto Le0
        Lca:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "getNetworkInfo Exception: "
            r3.<init>(r4)
            java.lang.String r0 = r0.toString()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r1)
        Le0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appusage.j0.c(android.content.Context):wq4.ii4");
    }

    public static boolean d() {
        Boolean bool = f72072k;
        if (bool != null) {
            return bool.booleanValue();
        }
        w20 w20VarB = b();
        Boolean boolValueOf = Boolean.valueOf(w20VarB != null && w20VarB.f413092o);
        f72072k = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static boolean e() {
        Boolean bool = f72070i;
        if (bool != null) {
            return bool.booleanValue();
        }
        w20 w20VarB = b();
        Boolean boolValueOf = Boolean.valueOf(w20VarB != null && w20VarB.f413091n);
        f72070i = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static boolean f() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.wxapp_comm_use_new, 0) == 1;
    }

    public static void g(w20 w20Var) {
        if (w20Var == null) {
            return;
        }
        LinkedList linkedList = w20Var.f413084d;
        String str = "";
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                db5 db5Var = (db5) it.next();
                str = str + "refer_id:" + db5Var.f397269d + "  zh_cn:" + db5Var.f397270e + ", ";
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "printCommUseConfig refer_info size:%d", Integer.valueOf(linkedList.size()));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "printCommUseConfig commUseConfig show_type\uff1a%d, history_show_type:%d, no_response_ms_when_refresh:%d, refresh_immediately:%b, commonUsedNextReqExtraData:%s, updateLoadingWaitMs:%d, report_ssid:%b, report_location:%b, get_location_wait_ms:%d, next_req_interval_s:%d, overview_extra_data:%s, out:%s", Integer.valueOf(w20Var.f413085e), Integer.valueOf(w20Var.f413086f), Integer.valueOf(w20Var.f413088h), Boolean.valueOf(w20Var.f413087g), w20Var.f413089i, Integer.valueOf(w20Var.f413090m), Boolean.valueOf(w20Var.f413091n), Boolean.valueOf(w20Var.f413092o), Integer.valueOf(w20Var.f413093p), Integer.valueOf(w20Var.f413095r), w20Var.f413094q, str);
    }
}
