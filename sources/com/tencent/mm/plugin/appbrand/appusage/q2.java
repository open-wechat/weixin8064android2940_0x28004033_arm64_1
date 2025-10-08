package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;

/* loaded from: classes8.dex */
public abstract class q2 {

    /* renamed from: a */
    public static final n2 f72140a = new n2();

    public static boolean a() {
        if (!rg0.j1.a()) {
            return false;
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_END_TIME_SECOND_LONG;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        boolean z16 = jLongValue > x8.i1();
        if (!z16 && jLongValue > 0) {
            rg0.j1.u().d().x(y2Var, 0L);
            p2 p2Var = p2.f72131a;
            p2Var.b((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_MSG_ID_STRING, ""), ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_PUSH_TIME_LONG, 0L)).longValue(), 3, p2Var.a());
        }
        return z16;
    }

    public static void b(boolean z16, long j16, long j17) {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_LOCATION_REPORT_END_TIME_SECOND_LONG, Long.valueOf(z16 ? x8.i1() + Math.max(0L, j16) : 0L));
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_LOCATION_REPORT_FREQUENCY_SECOND_LONG;
        if (!z16) {
            j17 = Database.DictDefaultMatchValue;
        }
        r2VarD.x(y2Var, Long.valueOf(j17));
    }

    public static void c(boolean z16, long j16) {
        long jMax;
        if (!z16) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_END_TIME_SECOND_LONG, 0L);
            return;
        }
        if (j16 == 0) {
            jMax = Database.DictDefaultMatchValue;
        } else {
            jMax = Math.max(0L, j16) + x8.i1();
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_END_TIME_SECOND_LONG, Long.valueOf(jMax));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_SHOW_RED_DOT_ONCE_BOOLEAN, Boolean.TRUE);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_HAS_REPORTED_SEE_RED_DOT_BOOLEAN, Boolean.FALSE);
        p2 p2Var = p2.f72131a;
        p2Var.b((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_MSG_ID_STRING, ""), ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_PUSH_TIME_LONG, 0L)).longValue(), 1, p2Var.a());
    }
}
