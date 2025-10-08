package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Locale;
import java.util.Map;
import wq4.lf5;
import wq4.qf5;
import wq4.rf5;

/* loaded from: classes8.dex */
public abstract class v {
    public static boolean a(String str, Map map) {
        if (map.get(str) != null) {
            return false;
        }
        if (map.get(str + ".resType") != null) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(".subType");
        return map.get(sb6.toString()) == null;
    }

    public static boolean b(String str, String str2, Map map, boolean z16) {
        String str3 = String.format("%s.%s.%s", str, str2, "Resource");
        int iA = b0.a(str2);
        if (a(str3, map)) {
            return true;
        }
        int i16 = 0;
        boolean zD = d(iA, str3, map, z16) | false;
        while (true) {
            i16++;
            String str4 = String.format(Locale.US, "%s.%s.%s%d", str, str2, "Resource", Integer.valueOf(i16));
            if (a(str4, map)) {
                return zD;
            }
            zD |= d(iA, str4, map, z16);
        }
    }

    public static void c(String str, String str2, Map map, boolean z16) {
        if (a(String.format("%s.%s", str, str2), map)) {
            return;
        }
        boolean zB = b(str, str2, map, z16) | false;
        int i16 = 0;
        while (true) {
            i16++;
            if (a(String.format(Locale.US, "%s.%s%d", str, str2, Integer.valueOf(i16)), map)) {
                break;
            } else {
                zB |= b(str, str2, map, z16);
            }
        }
        int iA = b0.a(str2);
        if ((iA & 1) > 0) {
            e0.a(0L, 32L);
            if (zB) {
                return;
            }
            e0.a(0L, 33L);
            return;
        }
        if ((iA & 2) > 0) {
            e0.a(0L, 35L);
            if (zB) {
                return;
            }
            e0.a(0L, 36L);
            return;
        }
        if ((iA & 4) > 0) {
            e0.a(0L, 38L);
            if (zB) {
                return;
            }
            e0.a(0L, 39L);
        }
    }

    public static boolean d(int i16, String str, Map map, boolean z16) {
        if (map.get(str + ".resType") == null) {
            if (map.get(str + ".subType") == null) {
                return true;
            }
        }
        if ((i16 & 4) > 0) {
            int iO = x8.O((String) map.get(str + ".resType"), -1);
            int iO2 = x8.O((String) map.get(str + ".subType"), -1);
            if (-1 == iO || -1 == iO2) {
                return false;
            }
            lf5 lf5Var = new lf5();
            lf5Var.f404023d = iO2;
            rf5 rf5Var = new rf5();
            lf5Var.f404024e = rf5Var;
            rf5Var.f409025e = x8.O((String) map.get(str + ".resVer"), 0);
            lf5Var.f404028i = (String) map.get(str + ".sampleID");
            lf5Var.f404027h = x8.O((String) map.get(str + ".reportID"), 0);
            lf5Var.f404026g = 4;
            p.c().g(iO, lf5Var, true);
            e0.a((long) lf5Var.f404027h, 40L);
            return true;
        }
        if (!((i16 & 1) > 0)) {
            if (!((i16 & 2) > 0)) {
                return false;
            }
            int iO3 = x8.O((String) map.get(str + ".resType"), -1);
            int iO4 = x8.O((String) map.get(str + ".subType"), -1);
            if (-1 == iO3 || -1 == iO4) {
                return false;
            }
            lf5 lf5Var2 = new lf5();
            qf5 qf5Var = new qf5();
            lf5Var2.f404025f = qf5Var;
            lf5Var2.f404023d = iO4;
            qf5Var.f408244e = (String) map.get(str + ".resKey");
            lf5Var2.f404025f.f408243d = x8.O((String) map.get(str + ".resKeyVersion"), 0);
            lf5Var2.f404028i = (String) map.get(str + ".sampleID");
            lf5Var2.f404027h = x8.O((String) map.get(str + ".reportID"), 0);
            lf5Var2.f404026g = 2;
            rf5 rf5Var2 = new rf5();
            lf5Var2.f404024e = rf5Var2;
            rf5Var2.f409030m = (String) map.get(str + ".originalmd5");
            p.c().f(iO3, lf5Var2, true, z16 ^ true);
            e0.a((long) lf5Var2.f404027h, 37L);
            return true;
        }
        String str2 = (String) map.get(str + ".CDNUrl");
        int iO5 = x8.O((String) map.get(str + ".subType"), -1);
        int iO6 = x8.O((String) map.get(str + ".resType"), -1);
        String str3 = (String) map.get(str + ".md5");
        int iO7 = x8.O((String) map.get(str + ".priority"), 0);
        if (x8.K0(str2) || x8.K0(str3) || -1 == iO5 || -1 == iO6 || iO7 < 0) {
            return false;
        }
        lf5 lf5Var3 = new lf5();
        lf5Var3.f404024e = new rf5();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(".fileEncrypt");
        int i17 = x8.O((String) map.get(sb6.toString()), 0) > 0 ? 1 : 0;
        if (x8.O((String) map.get(str + ".fileCompress"), 0) > 0) {
            i17 |= 2;
        }
        lf5Var3.f404023d = iO5;
        lf5Var3.f404032p = x8.O((String) map.get(str + ".networkType"), 2);
        lf5Var3.f404029m = x8.O((String) map.get(str + ".expireTime"), 1);
        rf5 rf5Var3 = lf5Var3.f404024e;
        rf5Var3.f409026f = str2;
        rf5Var3.f409025e = x8.O((String) map.get(str + ".resVer"), 0);
        rf5 rf5Var4 = lf5Var3.f404024e;
        rf5Var4.f409024d = str3;
        rf5Var4.f409030m = (String) map.get(str + ".originalmd5");
        rf5 rf5Var5 = lf5Var3.f404024e;
        rf5Var5.f409027g = i17;
        rf5Var5.f409028h = null;
        rf5Var5.f409029i = null;
        lf5Var3.f404034r = iO7;
        lf5Var3.f404026g = 1;
        lf5Var3.f404027h = x8.O((String) map.get(str + ".reportID"), 0);
        lf5Var3.f404028i = (String) map.get(str + ".sampleID");
        lf5Var3.f404030n = x8.O((String) map.get(str + ".retryTime"), 3);
        lf5Var3.f404033q = x8.O((String) map.get(str + ".retryInterval"), 0);
        lf5Var3.f404031o = 0;
        p.c().e(iO6, lf5Var3, true);
        e0.a((long) lf5Var3.f404027h, 34L);
        return true;
    }
}
