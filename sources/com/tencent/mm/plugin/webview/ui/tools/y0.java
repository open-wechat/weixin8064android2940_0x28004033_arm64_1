package com.tencent.mm.plugin.webview.ui.tools;

import android.content.SharedPreferences;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public abstract class y0 {
    public static void a(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewReporter", "p1 is null, skip rest logit.", null);
            return;
        }
        try {
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("qar_cycle_rec", 0);
            StringBuilder sb6 = new StringBuilder("qab_tick_");
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
            String string = sb6.toString();
            long j16 = sharedPreferences.getLong(string, 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - j16 > TimeUnit.HOURS.toMillis(24L)) {
                sharedPreferences.edit().putLong(string, jCurrentTimeMillis).commit();
                ql3.f.INSTANCE.idkeyStat(943L, 1L, 1L, false);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewReporter", th6, "", new Object[0]);
        }
    }

    public static void b(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewReporter", "p1 is null, skip rest logit.", null);
            return;
        }
        try {
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("qar_cycle_rec", 0);
            StringBuilder sb6 = new StringBuilder("qaj_tick_");
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
            String string = sb6.toString();
            long j16 = sharedPreferences.getLong(string, 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - j16 > TimeUnit.HOURS.toMillis(24L)) {
                sharedPreferences.edit().putLong(string, jCurrentTimeMillis).commit();
                ql3.f fVar = ql3.f.INSTANCE;
                fVar.e(16195, str.replace(",", "%2C"), false, true);
                fVar.idkeyStat(943L, 0L, 1L, false);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewReporter", th6, "", new Object[0]);
        }
    }
}
