package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public abstract class r0 {
    /* JADX WARN: Removed duplicated region for block: B:36:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(boolean r5) {
        /*
            com.tencent.mm.accessibility.uitl.AccUtil r0 = com.tencent.mm.accessibility.uitl.AccUtil.INSTANCE
            boolean r0 = r0.isAccessibilityEnabled()
            r1 = 0
            if (r0 == 0) goto La
            return r1
        La:
            java.lang.String r0 = "AppBrandLauncherUIForceEntryConfig"
            com.tencent.mm.sdk.platformtools.r4 r2 = com.tencent.mm.sdk.platformtools.r4.M(r0)
            java.lang.String r3 = "getSingleMMKV(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            java.lang.String r4 = "KEY_FORCE_WE_USE_FAKE_NATIVE"
            boolean r2 = r2.getBoolean(r4, r1)
            r4 = 1
            if (r2 == 0) goto L21
            if (r5 != 0) goto L21
            return r4
        L21:
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.M(r0)
            kotlin.jvm.internal.o.f(r0, r3)
            java.lang.String r2 = "KEY_FORCE_NATIVE_LAUNCHER"
            boolean r0 = r0.getBoolean(r2, r1)
            boolean r2 = vc1.a.c()
            if (r2 != 0) goto L47
            com.tencent.mm.plugin.appbrand.app.k0 r2 = com.tencent.mm.plugin.appbrand.app.k0.f70805a
            com.tencent.mm.sdk.platformtools.r4 r2 = r2.a()
            java.lang.String r3 = ".sysmsg.UpdateWxaUserSwitchNotify.DiscoveryEntranceUseFake"
            int r2 = r2.getInt(r3, r1)
            if (r2 != r4) goto L44
            r2 = r4
            goto L45
        L44:
            r2 = r1
        L45:
            if (r2 == 0) goto L4c
        L47:
            if (r0 != 0) goto L4c
            if (r5 != 0) goto L4c
            return r4
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appusage.r0.a(boolean):boolean");
    }

    public static boolean b() {
        Integer num = x2.f72236d;
        if (rg0.j1.a()) {
            return ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_USAGE_RECORD_HAS_FAVORITE_BOOLEAN, Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public static boolean c() {
        if (rg0.j1.a()) {
            return ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_USAGE_RECORD_HAS_HISTORY_BOOLEAN, Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public static boolean d() {
        if (!rg0.j1.a()) {
            return false;
        }
        if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("WeAppForbiddenSwitch", 0) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEntranceLogic", "showInFindMore, WeAppForbiddenSwitch == 1, not show", null);
            return false;
        }
        if (!(b() || c())) {
            f2[] f2VarArr = f2.f72023d;
            if (!(!rg0.j1.a() ? false : ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_SHOW_RED_DOT_ONCE_BOOLEAN, Boolean.FALSE)).booleanValue())) {
                return false;
            }
        }
        return true;
    }

    public static boolean e() {
        if (rg0.j1.a()) {
            return ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_SHOW_NEW_BOOLEAN, Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public static void f(boolean z16, boolean z17, String str) {
        if (rg0.j1.a()) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_APP_BRAND_USAGE_RECORD_HAS_HISTORY_BOOLEAN;
            Boolean bool = (Boolean) r2VarD.m(y2Var, null);
            boolean z18 = false;
            if (bool != null && !bool.booleanValue() && z16) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_SHOW_NEW_BOOLEAN, Boolean.TRUE);
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                boolean z19 = x8.f182599a;
                g0Var.c(14112, 1, "", 0L, 1, 1);
                z18 = true;
            }
            rg0.j1.u().d().x(y2Var, Boolean.valueOf(z16));
            if (z17 && z18) {
                c cVar = d.f72001a;
                if (d.f72003c) {
                    AtomicBoolean atomicBoolean = e.f72012a;
                    e.f72012a.set(true);
                    return;
                }
                com.tencent.mm.plugin.appbrand.ui.a5 a5VarBa = h9.Ba();
                if (a5VarBa != null) {
                    a5VarBa.f84275d = -1;
                    a5VarBa.f84276e = str;
                }
            }
        }
    }
}
