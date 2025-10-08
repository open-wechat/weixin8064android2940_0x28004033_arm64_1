package wf5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.widget.Toast;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.xweb.t0;
import com.tencent.xweb.u0;
import com.tencent.xwebsdk.BuildConfig;
import gg5.b1;
import gg5.m0;
import gg5.w3;
import gg5.x3;
import gg5.y3;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class u {
    public static void a(Context context, String str, boolean z16, boolean z17, ValueCallback valueCallback) {
        hg5.p pVar = new hg5.p();
        r rVar = new r(str, z16, context, pVar, z17, valueCallback);
        pVar.f261533a = str;
        pVar.f261534b = rVar;
        HashMap map = new HashMap();
        map.put("UpdaterCheckType", "1");
        pVar.c(context, map);
    }

    public static boolean b(Context context, String str, String str2, boolean z16) {
        if (FlattProperty.PROC_ALL.equalsIgnoreCase(str) || TextUtils.isEmpty(str)) {
            b1.g(context, "\u5f00\u59cb\u68c0\u6d4b\u6240\u6709\u63d2\u4ef6\u66f4\u65b0", false);
            m0.R(true);
            eg5.p.T().N();
            HashMap map = new HashMap();
            map.put("UpdaterCheckType", str2);
            hg5.t tVar = new hg5.t();
            tVar.n(map, "", null);
            tVar.e(new String[0]);
        } else if (BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO.equalsIgnoreCase(str)) {
            a(context, BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO, z16, false, null);
        } else if (BuildConfig.PLUGIN_NAME_PDF.equalsIgnoreCase(str)) {
            a(context, BuildConfig.PLUGIN_NAME_PDF, z16, false, null);
        } else if (BuildConfig.PLUGIN_NAME_PPT.equalsIgnoreCase(str)) {
            a(context, BuildConfig.PLUGIN_NAME_PPT, z16, false, null);
        } else if (BuildConfig.PLUGIN_NAME_WORD.equalsIgnoreCase(str)) {
            a(context, BuildConfig.PLUGIN_NAME_WORD, z16, false, null);
        } else if (BuildConfig.PLUGIN_NAME_EXCEL.equalsIgnoreCase(str)) {
            a(context, BuildConfig.PLUGIN_NAME_EXCEL, z16, false, null);
        } else if (BuildConfig.PLUGIN_NAME_OFFICE.equalsIgnoreCase(str)) {
            a(context, BuildConfig.PLUGIN_NAME_OFFICE, z16, false, null);
        } else {
            if (!BuildConfig.PLUGIN_NAME_TXT.equalsIgnoreCase(str)) {
                b1.g(context, "\u68c0\u6d4b\u63d2\u4ef6\u66f4\u65b0\u5931\u8d25\uff0c\u53c2\u6570\u9519\u8bef", z16);
                return false;
            }
            a(context, BuildConfig.PLUGIN_NAME_TXT, z16, false, null);
        }
        return true;
    }

    public static boolean c(String str, com.tencent.xweb.m mVar) {
        u0 u0Var = t0.f204586a;
        String[] strArr = (str == null || str.isEmpty() || FlattProperty.PROC_ALL.equalsIgnoreCase(str)) ? com.tencent.xweb.n.f204329c : new String[]{str};
        String strJ = u0Var.j(strArr, mVar);
        w3.f("XWebDebugPluginHelper", "forceUseOfficeReader, result:" + strJ + ", useOfficeReader:" + mVar + ", ext:" + str);
        if (strJ.isEmpty()) {
            return false;
        }
        com.tencent.xweb.g.c(strArr);
        return true;
    }

    public static String d() {
        String strD;
        StringBuilder sb6 = new StringBuilder("\n\n>>>>>> plugin info start >>>>>>\n plugin config url = ");
        sb6.append(y3.b());
        sb6.append("\n plugin config period(minutes) = ");
        sb6.append(y3.c() / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
        sb6.append("\n\n plugin version:");
        Iterator it = ((ArrayList) hg5.m.b()).iterator();
        while (it.hasNext()) {
            hg5.h hVar = (hg5.h) it.next();
            if (hVar != null) {
                sb6.append("\n ");
                sb6.append(hVar.m());
                sb6.append(" = ");
                sb6.append(hVar.f(true));
            }
        }
        sb6.append("\n\n plugin commands:");
        com.tencent.xweb.c cVarZ = com.tencent.xweb.c.z();
        cVarZ.getClass();
        try {
            strD = cVarZ.d();
        } catch (Throwable th6) {
            w3.d("CommandCfgPlugin", "getAbstractInfo error", th6);
            strD = "";
        }
        if (strD == null || strD.isEmpty()) {
            sb6.append("\n null\n");
        } else {
            sb6.append("\n");
            sb6.append(strD);
        }
        sb6.append("\n\n xfiles setting:\n disable cache = ");
        u0 u0Var = t0.f204586a;
        SharedPreferences sharedPreferencesF = x3.f();
        sb6.append(sharedPreferencesF == null ? false : sharedPreferencesF.getBoolean("fr_disable_cache", false));
        sb6.append("\n disable crash detect = ");
        SharedPreferences sharedPreferencesF2 = x3.f();
        sb6.append(sharedPreferencesF2 == null ? false : sharedPreferencesF2.getBoolean("fr_disable_crash_detect", false));
        sb6.append("\n\n plugin scheduler:");
        Iterator it5 = ((ArrayList) hg5.m.b()).iterator();
        while (it5.hasNext()) {
            hg5.h hVar2 = (hg5.h) it5.next();
            if (hVar2 != null) {
                hg5.a aVarA = hg5.b.a(hVar2.m());
                sb6.append("\n ");
                sb6.append(aVarA.c());
            }
        }
        hg5.a aVar = new hg5.a("");
        sb6.append("\n plugin update match gap backward(update speed) = ");
        sb6.append(aVar.d(aVar.f(false)));
        sb6.append("\n plugin update match gap forward(\u63d0\u524d\u66f4\u65b0) = ");
        sb6.append(aVar.d(aVar.f(true)));
        sb6.append(e());
        sb6.append("\n<<<<<< plugin info end <<<<<<\n");
        return "" + sb6.toString();
    }

    public static String e() {
        StringBuilder sb6 = new StringBuilder("\n\n file reader type:");
        String[] strArr = com.tencent.xweb.n.f204327a;
        for (int i16 = 0; i16 < 15; i16++) {
            String str = strArr[i16];
            sb6.append("\n ");
            sb6.append(str);
            sb6.append(":  cmd-tools-");
            sb6.append(com.tencent.xweb.c.z().y(str, "tools"));
            sb6.append("  cmd-appbrand-");
            sb6.append(com.tencent.xweb.c.z().y(str, "appbrand"));
        }
        sb6.append("\n\n use office reader:");
        String[] strArr2 = com.tencent.xweb.n.f204329c;
        for (int i17 = 0; i17 < 9; i17++) {
            String str2 = strArr2[i17];
            sb6.append("\n ");
            sb6.append(str2);
            sb6.append(": force-");
            sb6.append(t0.f204586a.b(str2));
            sb6.append("  cmd-tools-");
            sb6.append(com.tencent.xweb.c.z().x(str2, "tools"));
            sb6.append("  cmd-appbrand-");
            sb6.append(com.tencent.xweb.c.z().x(str2, "appbrand"));
            sb6.append("  cmd-mm-");
            sb6.append(com.tencent.xweb.c.z().x(str2, "mm"));
        }
        return sb6.toString();
    }

    public static boolean f(Context context, String str, boolean z16, boolean z17, ValueCallback valueCallback) {
        File file = new File(Environment.getExternalStorageDirectory().getPath());
        if (file.listFiles() == null) {
            Toast.makeText(context, "\u8bf7\u786e\u8ba4\u5e94\u7528\u6743\u9650\uff0c\u5728\u6743\u9650\u7ba1\u7406\u6253\u5f00\u5e94\u7528\u7684\u8bfb\u5199\u5b58\u50a8\u6743\u9650", 0).show();
            valueCallback.onReceiveValue(Boolean.FALSE);
            return false;
        }
        hg5.h hVarD = hg5.m.d(str);
        if (hVarD == null) {
            Toast.makeText(context, "\u627e\u4e0d\u5230\u5bf9\u5e94\u63d2\u4ef6", 0).show();
            valueCallback.onReceiveValue(Boolean.FALSE);
            return false;
        }
        String str2 = BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO.equals(str) ? "xweb_fullscreen_video.js" : BuildConfig.PLUGIN_NAME_PPT.equals(str) ? "xfiles_ppt_reader.zip" : BuildConfig.PLUGIN_NAME_PDF.equals(str) ? z17 ? "xfiles_pdf_reader_arm64.zip" : "xfiles_pdf_reader_arm.zip" : BuildConfig.PLUGIN_NAME_WORD.equals(str) ? z17 ? "xfiles_word_reader_arm64.zip" : "xfiles_word_reader_arm.zip" : BuildConfig.PLUGIN_NAME_EXCEL.equals(str) ? "xfiles_excel_reader.zip" : BuildConfig.PLUGIN_NAME_OFFICE.equals(str) ? z17 ? "xfiles_office_reader_arm64.zip" : "xfiles_office_reader_arm.zip" : BuildConfig.PLUGIN_NAME_TXT.equals(str) ? "xfiles_txt_reader.zip" : "";
        new t(context, hVarD, -1, z16, str2, file.getPath() + "/apkxwebtest/" + str2, false, valueCallback).e(new Void[0]);
        return true;
    }
}
