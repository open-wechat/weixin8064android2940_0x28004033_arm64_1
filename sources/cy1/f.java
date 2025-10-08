package cy1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public abstract class f {
    public static String a() {
        int i16 = fx1.b.i();
        if (i16 == 0) {
            return "-1";
        }
        String strC = gx1.c.c("mmkv_key_hellsess_dtail_RptChe_" + i16);
        if (strC == null || strC.isEmpty()) {
            return null;
        }
        return strC;
    }

    public static String b() {
        int i16 = fx1.b.i();
        if (i16 == 0) {
            return "-1";
        }
        String strC = gx1.c.c("mmkv_key_hellsess_merge_RptChe_" + i16);
        if (strC == null || strC.isEmpty()) {
            return null;
        }
        return strC;
    }

    public static String c() {
        int i16 = fx1.b.i();
        if (i16 == 0) {
            return "-1";
        }
        String strC = gx1.c.c("mmkv_key_hellSenubARptChe_" + i16);
        if (strC == null || strC.isEmpty()) {
            return null;
        }
        return strC;
    }

    public static void d(String str) {
        int i16 = fx1.b.i();
        if (i16 == 0) {
            return;
        }
        if (str == null) {
            str = "";
        }
        try {
            gx1.c.e("mmkv_key_hellsess_dtail_RptChe_" + i16, str);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellSessionReportCache", e16, "HellSessionReportCache.writeBackOfFlow", new Object[0]);
        }
    }

    public static void e(String str) {
        int i16 = fx1.b.i();
        if (i16 == 0) {
            return;
        }
        if (str == null) {
            str = "";
        }
        try {
            gx1.c.e("mmkv_key_hellsess_merge_RptChe_" + i16, str);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellSessionReportCache", e16, "HellSessionReportCache.writeBackOfFlow", new Object[0]);
        }
    }

    public static void f(String str) {
        int i16 = fx1.b.i();
        if (i16 == 0) {
            return;
        }
        if (str == null) {
            str = "";
        }
        try {
            gx1.c.e("mmkv_key_hellSenubARptChe_" + i16, str);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellSessionReportCache", e16, "writeBackOfSessionUBA.writeBackOfFlow", new Object[0]);
        }
    }

    public static void g(String str) {
        String str2;
        if (str == null || str.isEmpty()) {
            return;
        }
        String strA = a();
        if (strA == null || strA.isEmpty()) {
            d(System.currentTimeMillis() + "@" + str);
            return;
        }
        if ("-1".equals(strA)) {
            m2.e("HABBYGE-MALI.HellSessionReportCache", "storeSessionDetail not login", null);
            return;
        }
        if (strA.split("@").length <= 1) {
            str2 = strA + "@" + str;
        } else {
            str2 = strA + "|" + str;
        }
        d(str2);
    }

    public static void h(String str) {
        String str2;
        if (str == null || str.isEmpty()) {
            return;
        }
        String strB = b();
        if (strB == null || strB.isEmpty()) {
            e(System.currentTimeMillis() + "@" + str);
            return;
        }
        if ("-1".equals(strB)) {
            m2.e("HABBYGE-MALI.HellSessionReportCache", "storeSessionDetail not login", null);
            return;
        }
        if (strB.split("@").length <= 1) {
            str2 = strB + "@" + str;
        } else {
            str2 = strB + "|" + str;
        }
        e(str2);
    }

    public static void i(String str) {
        String str2;
        if (str == null || str.isEmpty()) {
            return;
        }
        String strC = c();
        if (strC == null || strC.isEmpty()) {
            f(System.currentTimeMillis() + "@" + str);
            return;
        }
        if ("-1".equals(strC)) {
            m2.e("HABBYGE-MALI.HellSessionReportCache", "storeFlow not login", null);
            return;
        }
        if (strC.split("@").length <= 1) {
            str2 = strC + "@" + str;
        } else {
            str2 = strC + "|" + str;
        }
        f(str2);
    }
}
