package gg5;

import android.content.SharedPreferences;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import com.tencent.xweb.WebView;
import com.tencent.xwebsdk.BuildConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class t0 {

    /* renamed from: a */
    public static String f247070a = "";

    /* renamed from: b */
    public static boolean f247071b;

    /* renamed from: c */
    public static com.tencent.xweb.n1 f247072c = null;

    /* renamed from: d */
    public static boolean f247073d = false;

    public static String a() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public static int b() {
        if (f247070a.equals("mm")) {
            return 30;
        }
        if (f247070a.equals("tools")) {
            return 36;
        }
        if (f247070a.equals("appbrand")) {
            return 48;
        }
        return f247070a.equals("support") ? 54 : -1;
    }

    public static int c(String str) {
        if (str.startsWith("https://servicewechat.com/")) {
            return 0;
        }
        return (str.startsWith("http://mp.weixin.qq.com/") || str.startsWith("https://mp.weixin.qq.com/") || str.startsWith("https://servicewechat.com/preload/") || str.startsWith("http://mp.weixinbridge.com/")) ? 1 : 2;
    }

    public static void d(long j16, int i16) {
        com.tencent.xweb.n1 n1Var = f247072c;
        if (n1Var != null) {
            n1Var.b(577L, j16, i16);
        }
    }

    public static void e(long j16, long j17, long j18) {
        com.tencent.xweb.n1 n1Var = f247072c;
        if (n1Var != null) {
            n1Var.b(j16, j17, j18);
        }
    }

    public static void f(long j16) {
        com.tencent.xweb.n1 n1Var = f247072c;
        if (n1Var == null || n1Var == null || j16 <= 0 || j16 >= 120000) {
            return;
        }
        n1Var.a(j61.y1.CTRL_INDEX, j61.y1.CTRL_INDEX, 16, 17, 1, (int) j16);
    }

    public static void g(String str, boolean z16) {
        if (f247072c == null) {
            return;
        }
        int i16 = z16 ? 55 : 63;
        if (BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO.equals(str)) {
            f247072c.b(577L, 188L, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_PPT.equals(str)) {
            f247072c.b(1068L, i16, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_PDF.equals(str)) {
            f247072c.b(1071L, i16, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_WORD.equals(str)) {
            f247072c.b(1069L, i16, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_EXCEL.equals(str)) {
            f247072c.b(1070L, i16, 1L);
        } else if (BuildConfig.PLUGIN_NAME_OFFICE.equals(str)) {
            f247072c.b(1544L, i16, 1L);
        } else if (BuildConfig.PLUGIN_NAME_TXT.equals(str)) {
            f247072c.b(1889L, i16, 1L);
        }
    }

    public static void h(String str, boolean z16) {
        if (f247072c == null) {
            return;
        }
        int i16 = z16 ? 54 : 62;
        if (BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO.equals(str)) {
            f247072c.b(577L, 187L, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_PPT.equals(str)) {
            f247072c.b(1068L, i16, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_PDF.equals(str)) {
            f247072c.b(1071L, i16, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_WORD.equals(str)) {
            f247072c.b(1069L, i16, 1L);
            return;
        }
        if (BuildConfig.PLUGIN_NAME_EXCEL.equals(str)) {
            f247072c.b(1070L, i16, 1L);
        } else if (BuildConfig.PLUGIN_NAME_OFFICE.equals(str)) {
            f247072c.b(1544L, i16, 1L);
        } else if (BuildConfig.PLUGIN_NAME_TXT.equals(str)) {
            f247072c.b(1889L, i16, 1L);
        }
    }

    public static void i(String str) {
        if (str == null || str.isEmpty() || f247072c == null) {
            return;
        }
        if (str.equalsIgnoreCase("ppt") || str.equalsIgnoreCase("pptx") || str.equalsIgnoreCase("dps")) {
            f247072c.b(com.tencent.xweb.n.j(str, false) ? 1544L : 1068L, 68L, 1L);
            return;
        }
        if (str.equalsIgnoreCase("pdf")) {
            f247072c.b(1071L, 68L, 1L);
            return;
        }
        if (str.equalsIgnoreCase("doc") || str.equalsIgnoreCase("docx") || str.equalsIgnoreCase("wps")) {
            f247072c.b(com.tencent.xweb.n.j(str, false) ? 1544L : 1069L, 68L, 1L);
            return;
        }
        if (str.equalsIgnoreCase("xls") || str.equalsIgnoreCase("xlsx") || str.equalsIgnoreCase("et")) {
            f247072c.b(com.tencent.xweb.n.j(str, false) ? 1544L : 1070L, 68L, 1L);
        } else if (str.equalsIgnoreCase("txt")) {
            f247072c.b(1889L, 68L, 1L);
        } else if (com.tencent.xweb.n.k(str)) {
            f247072c.b(1900L, 68L, 1L);
        }
    }

    public static void j(String str) {
        if (str == null || str.isEmpty() || f247072c == null) {
            return;
        }
        if (str.equalsIgnoreCase("ppt") || str.equalsIgnoreCase("pptx") || str.equalsIgnoreCase("dps")) {
            f247072c.b(com.tencent.xweb.n.j(str, false) ? 1544L : 1068L, 67L, 1L);
            return;
        }
        if (str.equalsIgnoreCase("pdf")) {
            f247072c.b(1071L, 67L, 1L);
            return;
        }
        if (str.equalsIgnoreCase("doc") || str.equalsIgnoreCase("docx") || str.equalsIgnoreCase("wps")) {
            f247072c.b(com.tencent.xweb.n.j(str, false) ? 1544L : 1069L, 67L, 1L);
            return;
        }
        if (str.equalsIgnoreCase("xls") || str.equalsIgnoreCase("xlsx") || str.equalsIgnoreCase("et")) {
            f247072c.b(com.tencent.xweb.n.j(str, false) ? 1544L : 1070L, 67L, 1L);
        } else if (str.equalsIgnoreCase("txt")) {
            f247072c.b(1889L, 67L, 1L);
        } else if (com.tencent.xweb.n.k(str)) {
            f247072c.b(1900L, 67L, 1L);
        }
    }

    public static void k(com.tencent.xweb.f1 f1Var, int i16) {
        if (w.b("kv_19307" + f1Var.toString() + "_" + i16)) {
            s0 s0Var = new s0(19307);
            s0Var.a(21, Integer.valueOf(i16));
            if (f1Var == com.tencent.xweb.f1.WV_KIND_CW || f1Var == com.tencent.xweb.f1.WV_KIND_PINUS) {
                s0Var.a(22, Integer.valueOf(XWalkEnvironment.h()));
            } else if (f1Var == com.tencent.xweb.f1.WV_KIND_SYS) {
                s0Var.a(22, Integer.valueOf(f.e()));
            } else {
                s0Var.a(22, 0);
            }
            s0Var.a(23, Integer.valueOf(BuildConfig.SDK_VERSION_CODE));
            if ("armeabi-v7a".equalsIgnoreCase(a.b())) {
                s0Var.a(24, 1);
            } else if ("arm64-v8a".equalsIgnoreCase(a.b())) {
                s0Var.a(24, 2);
            }
            s0Var.a(25, Integer.valueOf(f1Var.ordinal()));
            StringBuilder sb6 = s0Var.f247068a;
            sb6.toString();
            t(s0Var.f247069b, sb6.toString());
        }
    }

    public static void l(com.tencent.xweb.f1 f1Var) {
        String str;
        int i16;
        if (f247072c == null) {
            return;
        }
        com.tencent.xweb.f1 f1Var2 = com.tencent.xweb.f1.WV_KIND_CW;
        com.tencent.xweb.f1 f1Var3 = com.tencent.xweb.f1.WV_KIND_PINUS;
        if (f1Var == f1Var2 || f1Var == f1Var3) {
            str = "REPORT_APK_VER_TIME";
        } else {
            str = "REPORT_APK_VER_TIME_" + f1Var;
        }
        String str2 = new SimpleDateFormat("yyyyMMdd").format(new Date());
        String string = x3.g().getString(str, "");
        String str3 = string != null ? string : "";
        if (f1Var == f1Var2 || f1Var == f1Var3) {
            int i17 = x3.g().getInt("REPORT_XWEB_APK_VER", 0);
            int iD = XWalkEnvironment.d();
            if (iD <= 0) {
                return;
            }
            if (iD != i17 || !str2.equals(str3)) {
                f247072c.b(577L, (iD % 50) + 100, 1L);
                x3.g().edit().putInt("REPORT_XWEB_APK_VER", iD).commit();
            }
        }
        if (str2.equals(str3)) {
            return;
        }
        if (f1Var == f1Var2 || f1Var == f1Var3) {
            if (XWalkEnvironment.d() <= 0) {
                return;
            } else {
                i16 = 99;
            }
        } else if (f1Var != com.tencent.xweb.f1.WV_KIND_SYS) {
            return;
        } else {
            i16 = 97;
        }
        f247072c.b(577L, i16, 1L);
        x3.g().edit().putString(str, str2).commit();
    }

    public static void m(String str) {
        com.tencent.xweb.n1 n1Var = f247072c;
        if (n1Var != null) {
            n1Var.b(577L, 0L, 1L);
            if (f247070a.equals("tools") && str != null && c(str) == 1) {
                f247072c.b(903L, 103L, 1L);
            }
            if (f247071b) {
                return;
            }
            int i16 = f247070a.equals("tools") ? 70 : f247070a.equals("appbrand") ? 73 : -1;
            int iOrdinal = WebView.getCurrentModuleWebCoreType().ordinal() - 1;
            if (WebView.getCurrentModuleWebCoreType() == com.tencent.xweb.f1.WV_KIND_PINUS) {
                iOrdinal = 0;
            }
            if (i16 < 70 || iOrdinal < 0) {
                return;
            }
            f247071b = true;
            p(j61.y1.CTRL_INDEX, i16 + iOrdinal);
        }
    }

    public static void n(long j16) {
        com.tencent.xweb.n1 n1Var = f247072c;
        if (n1Var == null || j16 <= 0 || j16 >= 300000) {
            return;
        }
        n1Var.a(j61.y1.CTRL_INDEX, j61.y1.CTRL_INDEX, 2, 3, 1, (int) j16);
    }

    public static void o() {
        String strB = a.b();
        String str = "armeabi-v7a".equals(strB) ? "arm64-v8a" : "armeabi-v7a";
        int iG = XWalkEnvironment.g(strB);
        int iG2 = XWalkEnvironment.g(str);
        w3.f("WXWebReporter", "reportCoreInstalled, cur abi(" + strB + "), ver = " + iG + ", predown abi(" + str + "), ver = " + iG2);
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(iG);
        boolean zC = w.c("report_core_ver", sb6.toString());
        if (w.b("report_core_daily") || zC) {
            if (iG <= 0) {
                s(1367L, 251L, 1L);
            } else {
                s(1367L, (iG % 100) + 0, 1L);
            }
        }
        boolean zC2 = w.c("report_core_ver_predown", "" + iG2);
        if (w.b("report_core_daily_predown") || zC2) {
            if (iG2 <= 0) {
                s(1367L, 252L, 1L);
            } else {
                s(1367L, (iG2 % 100) + 100, 1L);
            }
        }
        if (!"armeabi-v7a".equalsIgnoreCase(strB)) {
            if ("arm64-v8a".equalsIgnoreCase(strB)) {
                p(com.tencent.mm.plugin.appbrand.jsapi.finder.c.CTRL_INDEX, 255);
                return;
            }
            return;
        }
        String strA = a.a();
        if ("armeabi-v7a".equalsIgnoreCase(strA)) {
            p(com.tencent.mm.plugin.appbrand.jsapi.finder.c.CTRL_INDEX, ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR);
        } else if ("arm64-v8a".equalsIgnoreCase(strA)) {
            p(com.tencent.mm.plugin.appbrand.jsapi.finder.c.CTRL_INDEX, 254);
        }
    }

    public static void p(int i16, int i17) {
        if (f247072c == null) {
            return;
        }
        SharedPreferences sharedPreferencesA = x3.a("REPORT_DAILY", true);
        String str = "id_" + i16 + "_key_" + i17;
        String str2 = new SimpleDateFormat("yyyyMMdd").format(new Date());
        if (str2.equals(sharedPreferencesA.getString(str, ""))) {
            return;
        }
        f247072c.b(i16, i17, 1L);
        sharedPreferencesA.edit().putString(str, str2).commit();
    }

    public static synchronized void q(String str, WebView webView) {
        if (f247072c == null) {
            return;
        }
        if (!f247073d) {
            int iB = b();
            int iOrdinal = WebView.getCurrentModuleWebCoreType().ordinal() - 1;
            if (WebView.getCurrentModuleWebCoreType() == com.tencent.xweb.f1.WV_KIND_PINUS) {
                iOrdinal = 0;
            }
            if (iB >= 30 && iOrdinal >= 0) {
                f247073d = true;
                p(k51.f.CTRL_INDEX, iB + 3 + iOrdinal);
            }
        }
        if (str != null && "https://servicewechat.com/preload/page-frame.html".equalsIgnoreCase(str.trim())) {
            f247072c.b(903L, 102L, 1L);
        }
        int iB2 = b();
        int iOrdinal2 = WebView.getCurrentModuleWebCoreType().ordinal() - 1;
        if (WebView.getCurrentModuleWebCoreType() == com.tencent.xweb.f1.WV_KIND_PINUS) {
            iOrdinal2 = 0;
        }
        if (iB2 >= 30 && iOrdinal2 >= 0) {
            f247072c.b(903L, iB2 + 0 + iOrdinal2, 1L);
        }
    }

    public static void r(com.tencent.xweb.f1 f1Var, boolean z16, String str) {
        int i16;
        com.tencent.xweb.n1 n1Var = f247072c;
        if (n1Var == null) {
            return;
        }
        if (f1Var == com.tencent.xweb.f1.WV_KIND_PINUS) {
            i16 = z16 ? 78 : 82;
        } else if (f1Var == com.tencent.xweb.f1.WV_KIND_CW) {
            i16 = z16 ? 77 : 81;
        } else if (f1Var != com.tencent.xweb.f1.WV_KIND_SYS) {
            return;
        } else {
            i16 = z16 ? 75 : 79;
        }
        n1Var.b(1749L, i16, 1L);
        dg5.s.a(f1Var, z16 ? 1 : 2, 2, false, str);
    }

    public static void s(long j16, long j17, long j18) {
        w3.f("WXWebReporter", "report idkey id = " + j16 + " key = " + j17 + " value = " + j18);
        com.tencent.xweb.n1 n1Var = f247072c;
        if (n1Var != null) {
            n1Var.b(j16, j17, j18);
        }
    }

    public static void t(int i16, String str) {
        com.tencent.xweb.n1 n1Var = f247072c;
        if (n1Var != null) {
            ((com.tencent.mm.xwebutil.a0) n1Var).getClass();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(i16, str);
        }
    }
}
