package com.tencent.mm.booter;

import nt0.n8;
import tq4.lf;

/* loaded from: classes7.dex */
public abstract class h2 {
    public static void a() {
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableForgroundService", 0);
        int iB2 = rj.m.b(n8.b().D(), 101);
        boolean zA = vs4.c.a() || (iB > 0 && iB2 >= 0 && iB2 <= iB);
        if (!zA) {
            zA = lf.f366630k;
        }
        if (!zA) {
            zA = vs4.c.a();
        }
        if (com.tencent.mm.sdk.platformtools.a0.f181947b == 1) {
            zA = false;
        }
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("system_config_prefs", 0).edit().putBoolean("set_service", zA).commit();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PostTaskSetPushForegroundService", "Set service, userHash:%d, prob:%d, enabled: %b  isalpha:%b channel:%d", Integer.valueOf(iB2), Integer.valueOf(iB), Boolean.valueOf(zA), Boolean.valueOf(lf.f366630k), Integer.valueOf(com.tencent.mm.sdk.platformtools.a0.f181947b));
    }
}
