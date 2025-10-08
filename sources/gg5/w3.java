package gg5;

import android.content.SharedPreferences;
import android.os.Process;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class w3 {

    /* renamed from: a */
    public static x f247087a;

    /* renamed from: b */
    public static final int f247088b = Process.myPid();

    public static void a(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        f(str, str2);
        if (XWalkEnvironment.isTurnOnKVLog) {
            String str3 = " " + str + APLogFileUtil.SEPARATOR_LOG + str2;
            String str4 = f247088b + APLogFileUtil.SEPARATOR_LOG + new SimpleDateFormat("MM-dd hh:mm:ss").format(new Date()) + APLogFileUtil.SEPARATOR_LOG + str3;
            SharedPreferences sharedPreferencesA = x3.a("UPDATELOG", true);
            try {
                String strSubstring = str4 + "\n" + sharedPreferencesA.getString("log", "");
                if (strSubstring.length() > 10240) {
                    strSubstring = strSubstring.substring(0, 5120);
                }
                sharedPreferencesA.edit().putString("log", strSubstring).apply();
            } catch (Throwable th6) {
                d("XWebLog", "addInitializeLog error", th6);
            }
        }
    }

    public static void b(String str, String str2) {
        e(str);
        x xVar = f247087a;
        if (xVar != null) {
            xVar.getClass();
        }
    }

    public static void c(String str, String str2) {
        String strE = e(str);
        x xVar = f247087a;
        if (xVar != null) {
            ((com.tencent.mm.xwebutil.z) xVar).getClass();
            com.tencent.mm.sdk.platformtools.m2.e(strE, str2, null);
        }
    }

    public static void d(String str, String str2, Throwable th6) {
        String strE = e(str);
        x xVar = f247087a;
        if (xVar != null) {
            ((com.tencent.mm.xwebutil.z) xVar).getClass();
            com.tencent.mm.sdk.platformtools.m2.n(strE, th6, str2, new Object[0]);
        }
    }

    public static String e(String str) {
        if (str != null && str.startsWith("MicroMsg")) {
            return str;
        }
        if (str != null && str.startsWith("XWeb.Core")) {
            return str;
        }
        return "XWeb.SDK." + str;
    }

    public static void f(String str, String str2) {
        String strE = e(str);
        x xVar = f247087a;
        if (xVar != null) {
            ((com.tencent.mm.xwebutil.z) xVar).getClass();
            com.tencent.mm.sdk.platformtools.m2.j(strE, str2, null);
        }
    }

    public static void g(String str, String str2) {
        String strE = e(str);
        x xVar = f247087a;
        if (xVar != null) {
            ((com.tencent.mm.xwebutil.z) xVar).getClass();
            com.tencent.mm.sdk.platformtools.m2.s(strE, str2, null);
        }
    }
}
