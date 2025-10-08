package com.tencent.mm.model.newabtest;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.o0;
import ht4.u0;
import java.util.Map;

/* loaded from: classes7.dex */
public class w implements o0 {
    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        if (str == null || str.length() <= 0 || !"event_updated".equals(str)) {
            return;
        }
        com.tencent.mm.storage.c cVarG0 = a0.da().G0("100205");
        if (cVarG0.isValid()) {
            Map mapY0 = cVarG0.y0();
            int iO = x8.O((String) mapY0.get("main_thread_watch_enable"), 65535);
            int iO2 = x8.O((String) mapY0.get("main_thread_watch_timeout"), 5000);
            int iO3 = x8.O((String) mapY0.get("main_thread_watch_log_loop"), 0);
            int iO4 = x8.O((String) mapY0.get("main_thread_watch_report"), 0);
            a3.f181960a.getSharedPreferences("system_config_prefs", 4).edit().putInt("main_thread_watch_enable", iO).putInt("main_thread_watch_timeout", iO2).putInt("main_thread_watch_log_loop", iO3).putInt("main_thread_watch_report", iO4).commit();
            m2.j("MicroMsg.SubCoreNewABTest", "summeranr MM_MAIN_THREAD_WATCH enable[%d] timeout[%d], loop[%d] report[%d]", Integer.valueOf(iO), Integer.valueOf(iO2), Integer.valueOf(iO3), Integer.valueOf(iO4));
        }
        a0.fa().getClass();
        com.tencent.mm.storage.c cVarG02 = a0.da().G0("100229");
        if (!cVarG02.isValid()) {
            a3.f181960a.getSharedPreferences("system_config_prefs", 4).edit().remove("client_server_diff_time_enable").remove("client_server_diff_time_interval").commit();
            m2.j("MicroMsg.SubCoreNewABTest", "[oneliang] client server diff time abtest is not valid, then delete data", null);
            return;
        }
        Map mapY02 = cVarG02.y0();
        int iO5 = x8.O((String) mapY02.get("UseSvrTime"), 0);
        int iO6 = x8.O((String) mapY02.get("MinDiffTime"), 0);
        a3.f181960a.getSharedPreferences("system_config_prefs", 4).edit().putInt("client_server_diff_time_enable", iO5).putInt("client_server_diff_time_interval", iO6).commit();
        m2.j("MicroMsg.SubCoreNewABTest", "[oneliang] client server diff time enable[%d] diffTime[%d]", Integer.valueOf(iO5), Integer.valueOf(iO6));
    }
}
