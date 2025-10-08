package gg5;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.net.URI;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class y3 {

    /* renamed from: a, reason: collision with root package name */
    public static long f247094a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f247095b = -1;

    /* renamed from: c, reason: collision with root package name */
    public static String f247096c;

    /* renamed from: d, reason: collision with root package name */
    public static String f247097d;

    public static String a() {
        String strD = d();
        if (f(strD)) {
            w3.a("XWebUpdateConfigUtil", "use test config url : ".concat(strD));
            return strD;
        }
        String str = f247096c;
        if (!f(str)) {
            eg5.k kVar = XWalkEnvironment.f321767a;
            w3.a("XWebUpdateConfigUtil", "use release config url = ".concat("https://dldir1v6.qq.com/weixin/android/wxweb/updateConfig.xml"));
            return "https://dldir1v6.qq.com/weixin/android/wxweb/updateConfig.xml";
        }
        w3.a("XWebUpdateConfigUtil", "use temp config url : " + str);
        return str;
    }

    public static String b() {
        String strE = e();
        if (f(strE)) {
            w3.a("XWebUpdateConfigUtil", "plugin use test config url: ".concat(strE));
            return strE;
        }
        String str = f247097d;
        if (!f(str)) {
            eg5.k kVar = XWalkEnvironment.f321767a;
            w3.a("XWebUpdateConfigUtil", "plugin use release config url: ".concat("https://dldir1v6.qq.com/weixin/android/wxweb/plugin/pluginUpdateConfig.xml"));
            return "https://dldir1v6.qq.com/weixin/android/wxweb/plugin/pluginUpdateConfig.xml";
        }
        w3.a("XWebUpdateConfigUtil", "plugin use temp config url: " + str);
        return str;
    }

    public static int c() {
        int i16 = f247095b;
        if (i16 > 0) {
            w3.a("XWebUpdateConfigUtil", "getPluginUpdatePeriod, use temp period:" + i16);
            return i16;
        }
        com.tencent.xweb.c cVarZ = com.tencent.xweb.c.z();
        cVarZ.getClass();
        int i17 = -1;
        try {
            String strG = cVarZ.g("setPluginConfigPeriod", "tools");
            if (strG != null && !strG.isEmpty()) {
                int i18 = Integer.parseInt(strG);
                if (i18 >= 30) {
                    i17 = i18 * 60 * 1000;
                }
            }
        } catch (Throwable th6) {
            w3.d("CommandCfgPlugin", "getCmdPluginUpdatePeriod error", th6);
        }
        if (i17 <= 0) {
            w3.a("XWebUpdateConfigUtil", "getPluginUpdatePeriod, use default period:90000000");
            return 90000000;
        }
        w3.a("XWebUpdateConfigUtil", "getPluginUpdatePeriod, use cmd period:" + i17);
        return i17;
    }

    public static String d() {
        SharedPreferences sharedPreferencesF = x3.f();
        if (sharedPreferencesF == null) {
            w3.c("XWebUpdateConfigUtil", "getTestBaseConfigUrl, sp is null");
            return "";
        }
        String string = sharedPreferencesF.getString("XWEB_TEST_CONFIG_URL", "");
        return (string == null || string.trim().isEmpty()) ? "" : string;
    }

    public static String e() {
        SharedPreferences sharedPreferencesF = x3.f();
        if (sharedPreferencesF == null) {
            w3.c("XWebUpdateConfigUtil", "getTestPluginConfigUrl, sp is null");
            return "";
        }
        String string = sharedPreferencesF.getString("XWEB_PLUGIN_TEST_CONFIG_URL", "");
        return (string == null || string.trim().isEmpty()) ? "" : string;
    }

    public static boolean f(String str) {
        if (str != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str.trim())) {
            try {
                URI uri = new URI(str.trim());
                if (!uri.getScheme().equals("https")) {
                    return false;
                }
                if (!uri.getHost().equals("dldir1.qq.com") && !uri.getHost().equals("dldir1v6.qq.com")) {
                    return false;
                }
                w3.f("XWebUpdateConfigUtil", "isValidConfigHost true, url:".concat(str));
                return true;
            } catch (Throwable th6) {
                w3.d("XWebUpdateConfigUtil", "isValidConfigHost error", th6);
            }
        }
        return false;
    }

    public static boolean g(String str) {
        SharedPreferences sharedPreferencesF = x3.f();
        if (sharedPreferencesF == null) {
            w3.c("XWebUpdateConfigUtil", "setTestBaseConfigUrl, sp is null");
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesF.edit();
        if (str == null || str.trim().isEmpty()) {
            editorEdit.remove("XWEB_TEST_CONFIG_URL");
        } else {
            if (!f(str)) {
                w3.c("XWebUpdateConfigUtil", "setTestBaseConfigUrl, url is invalid");
                return false;
            }
            editorEdit.putString("XWEB_TEST_CONFIG_URL", str.trim());
        }
        return editorEdit.commit();
    }

    public static boolean h(String str) {
        SharedPreferences sharedPreferencesF = x3.f();
        if (sharedPreferencesF == null) {
            w3.c("XWebUpdateConfigUtil", "setTestPluginConfigUrl, sp is null");
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesF.edit();
        if (str == null || str.trim().isEmpty()) {
            editorEdit.remove("XWEB_PLUGIN_TEST_CONFIG_URL");
        } else {
            if (!f(str)) {
                w3.c("XWebUpdateConfigUtil", "setTestPluginConfigUrl, url is invalid");
                return false;
            }
            editorEdit.putString("XWEB_PLUGIN_TEST_CONFIG_URL", str.trim());
        }
        return editorEdit.commit();
    }
}
