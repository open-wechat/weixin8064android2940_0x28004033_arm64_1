package gg5;

import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class w {
    static {
        new HashMap();
    }

    public static synchronized boolean a(String str, long j16) {
        if ("true".equals(com.tencent.xweb.b.m().f("dis_" + str))) {
            w3.f("FrequentLimiter", "canDo, dis_" + str + " is true");
            return false;
        }
        SharedPreferences sharedPreferencesA = x3.a("FREQUENT_LIMITER", false);
        long j17 = sharedPreferencesA.getLong(str, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - j17) >= j16) {
            sharedPreferencesA.edit().putLong(str, jCurrentTimeMillis).commit();
            return true;
        }
        w3.f("FrequentLimiter", "canDo, time not up for " + str);
        return false;
    }

    public static synchronized boolean b(String str) {
        SharedPreferences sharedPreferencesA = x3.a("REPORT_DAILY", true);
        String str2 = new SimpleDateFormat("yyyyMMdd").format(new Date());
        if (str2.equals(sharedPreferencesA.getString(str, ""))) {
            return false;
        }
        if (!"true".equals(com.tencent.xweb.c.z().f("dis_" + str))) {
            sharedPreferencesA.edit().putString(str, str2).commit();
            return true;
        }
        w3.f("FrequentLimiter", "canDoDaily, dis_" + str + " is true");
        return false;
    }

    public static synchronized boolean c(String str, String str2) {
        SharedPreferences sharedPreferencesA = x3.a("xweb_value_changed", false);
        String string = sharedPreferencesA.getString(str, "");
        if (string == null) {
            string = "";
        }
        if (string.equals(str2)) {
            return false;
        }
        sharedPreferencesA.edit().putString(str, str2).commit();
        return true;
    }
}
