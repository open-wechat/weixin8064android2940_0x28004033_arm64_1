package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes8.dex */
public class j2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f72079d;

    /* renamed from: e */
    public final /* synthetic */ k2 f72080e;

    public j2(k2 k2Var, String str) {
        this.f72080e = k2Var;
        this.f72079d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map mapC;
        this.f72080e.getClass();
        boolean zA = rg0.j1.a();
        Boolean boolValueOf = Boolean.valueOf(zA);
        String str = this.f72079d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPushNewOrRedDotLogic", "parseThenProcess, accReady %b, received xml %s", boolValueOf, str);
        if (zA && (mapC = da.c(str, "sysmsg", null)) != null && mapC.size() > 0) {
            String str2 = (String) mapC.get(".sysmsg.wxareddot.id");
            int iO = x8.O((String) mapC.get(".sysmsg.wxareddot.activitytype"), 0);
            if (x8.K0(str2)) {
                return;
            }
            if (iO == 1 || iO == 2) {
                int iO2 = x8.O((String) mapC.get(".sysmsg.wxareddot.close"), 0);
                long jU = x8.U((String) mapC.get(".sysmsg.wxareddot.pushtime"), 0L);
                long jU2 = x8.U((String) mapC.get(".sysmsg.wxareddot.duration"), 0L);
                long jU3 = x8.U((String) mapC.get(".sysmsg.wxareddot.frequency"), 0L);
                int iO3 = x8.O((String) mapC.get(".sysmsg.wxareddot.showType"), 0);
                int iO4 = x8.O((String) mapC.get(".sysmsg.wxareddot.reason"), 0);
                if (iO != 1) {
                    if (iO == 2 && !str2.equals((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_LOCATION_REPORT_MSG_ID_STRING, null))) {
                        q2.b(iO2 != 1, jU2, jU3);
                        return;
                    }
                    return;
                }
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_MSG_ID_STRING;
                if (str2.equals((String) r2VarD.m(y2Var, null)) || r0.e() || x8.l0(com.tencent.mm.sdk.platformtools.a3.f181960a).equals(AppBrandLauncherUI.class.getName())) {
                    return;
                }
                f2[] f2VarArr = f2.f72023d;
                boolean zA2 = rg0.j1.a();
                e2 e2Var = e2.FORCE_OFF;
                if ((!zA2 ? e2Var : e2.FORCE_ON) == e2Var) {
                    return;
                }
                rg0.j1.u().d().x(y2Var, str2);
                com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_PUSH_TIME_LONG;
                r2VarD2.x(y2Var2, Long.valueOf(jU));
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_SHOWTYPE_INT, Integer.valueOf(iO3));
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_REASON_INT, Integer.valueOf(iO4));
                if (iO2 == 1 && q2.a()) {
                    p2 p2Var = p2.f72131a;
                    p2Var.b((String) rg0.j1.u().d().m(y2Var, ""), ((Long) rg0.j1.u().d().m(y2Var2, 0L)).longValue(), 4, p2Var.a());
                }
                q2.c(iO2 != 1, jU2);
            }
        }
    }
}
