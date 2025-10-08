package wf5;

import android.os.Build;
import android.os.Bundle;
import com.eclipsesource.mmv8.Platform;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.xweb.WebView;
import com.tencent.xweb.f1;
import com.tencent.xweb.t0;
import com.tencent.xweb.t1;
import com.tencent.xweb.u0;
import gg5.m0;
import gg5.u3;
import gg5.w3;
import gg5.x3;
import gg5.y3;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class x {
    public static String a(String str) {
        f1 f1VarD;
        f1 f1Var = WebView.f204177m;
        f1 f1Var2 = f1.WV_KIND_PINUS;
        StringBuilder sb6 = new StringBuilder();
        sb6.append("\n   default core type:");
        sb6.append(f1Var2);
        com.tencent.xweb.b bVarM = com.tencent.xweb.b.m();
        String strG = bVarM.g("setwebtype", str);
        f1 f1VarValueOf = f1.WV_KIND_NONE;
        if (strG != null && !strG.isEmpty()) {
            try {
                f1VarValueOf = f1.valueOf(strG);
            } catch (Throwable th6) {
                w3.d(bVarM.n(), "convertWebType error", th6);
            }
        }
        f1 f1Var3 = f1.WV_KIND_NONE;
        if (f1VarValueOf != f1Var3) {
            com.tencent.xweb.b bVarM2 = com.tencent.xweb.b.m();
            String strG2 = bVarM2.g("setwebtype", str);
            if (strG2 == null || strG2.isEmpty()) {
                f1VarD = f1Var3;
                sb6.append("\n   has command type:");
                sb6.append(f1VarD);
            } else {
                try {
                    f1VarD = f1.valueOf(strG2);
                } catch (Throwable th7) {
                    w3.d(bVarM2.n(), "convertWebType error", th7);
                }
                sb6.append("\n   has command type:");
                sb6.append(f1VarD);
            }
        } else {
            f1VarD = f1Var2;
        }
        eg5.k kVar = XWalkEnvironment.f321767a;
        u0 u0Var = t0.f204586a;
        boolean z16 = true;
        if (u0Var.d(str, true) != f1Var3) {
            f1VarD = u0Var.d(str, true);
            sb6.append("\n   has abtest type:");
            sb6.append(f1VarD);
        }
        if (u0Var.d(str, false) != f1Var3) {
            f1VarD = u0Var.d(str, false);
            sb6.append("\n   has hardcode type:");
            sb6.append(f1VarD);
        }
        if (f1VarD == f1Var2 && !XWalkEnvironment.o()) {
            f1VarD = f1.WV_KIND_SYS;
            sb6.append("\n   prefer sys because xweb is not available");
        }
        if (t1.f()) {
            f1VarD = f1.WV_KIND_SYS;
            sb6.append("\n   prefer sys because child process monitor hit");
        }
        List list = gg5.r.f247056j;
        synchronized (gg5.r.class) {
            if (!x3.f().getBoolean("bIgnoreCrashWatch", false)) {
                if (gg5.r.d("LOAD_CORE", f1VarD, str).e()) {
                    w3.f("CrashWatchDog", "hasRecentCrash, SCENE_LOAD_CORE, module:" + str + ", kind:" + f1VarD);
                    gg5.t0.k(f1VarD, 1);
                } else if (gg5.r.d("CREATE_WEBVIEW", f1VarD, str).e()) {
                    w3.f("CrashWatchDog", "hasRecentCrash, SCENE_CREATE_WEBVIEW, module:" + str + ", kind:" + f1VarD);
                    gg5.t0.k(f1VarD, 2);
                }
            }
            z16 = false;
        }
        if (z16) {
            sb6.append("\n   will not use ");
            sb6.append(f1VarD);
            sb6.append(" because of CrashWatchDog hit");
        }
        sb6.insert(0, " module(" + str + ") webview core type:" + f1VarD);
        return sb6.toString();
    }

    public static String b(WebView webView) {
        int i16;
        String str;
        String strD;
        String str2;
        StringBuilder sb6 = new StringBuilder("\n local gray value = ");
        sb6.append(u3.b());
        sb6.append("\n local device gray value = ");
        sb6.append(u3.a());
        sb6.append("\n today gray value = ");
        sb6.append(u3.c());
        sb6.append("\n config period(minutes) = ");
        sb6.append(m0.l() / 60000);
        sb6.append("\n config url = ");
        sb6.append(y3.a());
        sb6.append("\n\n system apilevel = ");
        sb6.append(Build.VERSION.SDK_INT);
        sb6.append("\n target apilevel = ");
        sb6.append(XWalkEnvironment.f321769c.getApplicationInfo().targetSdkVersion);
        sb6.append("\n device brand = ");
        sb6.append(Build.BRAND);
        sb6.append("\n device model = ");
        sb6.append(Build.MODEL);
        sb6.append("\n device abi = ");
        sb6.append(gg5.a.a());
        sb6.append("\n runtime abi = ");
        sb6.append(gg5.a.b());
        sb6.append("\n system webview version = ");
        sb6.append(gg5.f.e());
        sb6.append("\n\n XWEB_TEST_MODE:false\n FORCE_XWEB_CORE:false\n NEED_TURN_OFF_DYNAMIC_CODE:false\n THIRD_PARD_RELEASE:false\n\n SHOULD_EMBED_XWEB_CORE:false\n XWEB_EMBED_LIB_MD5_MATCH = true\n EMBED_APK_VERSION(32/64) = 0/0\n embed try installed ver = ");
        sb6.append(x3.a("XWEB_EMBED_INSTALL_" + gg5.a.b(), false).getInt("INSTALLED_EMBED_VERSION", -1));
        sb6.append("\n installed ver for arm32 = ");
        sb6.append(XWalkEnvironment.g("armeabi-v7a"));
        sb6.append("\n installed ver for arm64 = ");
        sb6.append(XWalkEnvironment.g("arm64-v8a"));
        sb6.append("\n\n client version = 0x");
        Bundle bundle = XWalkEnvironment.f321780n;
        synchronized (bundle) {
            i16 = bundle.getInt("clientVersion", 0);
        }
        sb6.append(Integer.toHexString(i16));
        sb6.append("\n app info = ");
        sb6.append(XWalkEnvironment.dumpAppInfo());
        sb6.append("\n useragent = ");
        sb6.append(webView != null ? webView.getSettings().g() : Platform.UNKNOWN);
        String str3 = sb6.toString() + "\n\n>>>>>> wechat prefer webview core start >>>>>>\n";
        try {
            str = ((str3 + a("mm") + "\n") + a("tools") + "\n") + a("appbrand") + "\n";
        } catch (Throwable th6) {
            str = str3 + "dump module prefer webview core, error";
            w3.g("XWebDebugRuntimeHelper", "dump module prefer webview core, error:" + th6.getMessage());
        }
        String str4 = str + "<<<<<< wechat prefer webview core end <<<<<<";
        com.tencent.xweb.b bVarM = com.tencent.xweb.b.m();
        bVarM.getClass();
        try {
            strD = bVarM.d();
        } catch (Throwable th7) {
            w3.d(bVarM.n(), "getAbstractInfo error", th7);
            strD = "";
        }
        if (strD != null && !strD.isEmpty()) {
            str4 = ((str4 + "\n\n>>>>>> core config commands start >>>>>>\n") + strD) + "<<<<<< core config commands end <<<<<<";
        }
        String str5 = ((str4 + "\n\n>>>>>> core scheduler start >>>>>>") + "\n " + eg5.p.T().c()) + "\n " + eg5.o.V().c();
        eg5.p pVarT = eg5.p.T();
        String str6 = ((str5 + "\n\n update match gap backward(update speed) = " + pVarT.d(pVarT.f(false))) + "\n update match gap forward(\u63d0\u524d\u66f4\u65b0) = " + pVarT.d(pVarT.f(true))) + "\n<<<<<< core scheduler end <<<<<<";
        String str7 = "";
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS);
            if (eg5.p.T().u()) {
                String str8 = simpleDateFormat.format(new Date(eg5.p.T().i().f247036c));
                str7 = (((((((((" going to update to apk ver = " + eg5.p.T().i().f247046m.f247011e) + "\n update time = " + str8) + "\n is patch update = " + eg5.p.T().i().f247043j) + "\n can use cellular = " + eg5.p.T().i().f247042i) + "\n updateHourStart = " + eg5.p.T().i().f247046m.f247026t) + "\n updateHourEnd = " + eg5.p.T().i().f247046m.f247027u) + "\n versionId = " + eg5.p.T().i().f247046m.f247025s) + "\n try count = " + eg5.p.T().i().f247037d) + "\n try use shared core count = " + eg5.p.T().i().f247038e) + "\n";
            }
            str7 = str7 + " last fetch config time = " + simpleDateFormat.format(new Date(eg5.p.T().i().f247034a));
            str2 = str7 + "\n last fetch config abi = " + eg5.p.T().i().f247035b;
        } catch (Throwable th8) {
            w3.g("XWebDebugRuntimeHelper", "dump schedule updateInfo, error:" + th8.getMessage());
            str2 = str7 + "\n dump schedule updateInfo, error";
        }
        return ((str6 + "\n\n>>>>>> schedule updateInfo start >>>>>>\n") + str2) + "\n<<<<<< schedule updateInfo end <<<<<<";
    }

    public static String c(WebView webView) {
        String versionInfo;
        if (webView != null) {
            versionInfo = webView.getVersionInfo();
        } else if (WebView.K0()) {
            versionInfo = "pinus, sdkver:20250904, apkver:" + XWalkEnvironment.d();
        } else if (WebView.J0()) {
            versionInfo = "sys, sdkver:20250904, sysver:" + gg5.f.a();
        } else {
            versionInfo = "unknown, sdkver:20250904";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(versionInfo);
        sb6.append("\nprocess:");
        sb6.append(XWalkEnvironment.getProcessName());
        sb6.append(", module:");
        String str = "";
        sb6.append(XWalkEnvironment.m(""));
        String string = sb6.toString();
        if (webView == null || webView.getCurrentInstanceWebCoreType() != f1.WV_KIND_PINUS) {
            return string;
        }
        int iK = XWalkEnvironment.k();
        if (iK == 0) {
            str = "Single";
        } else if (iK == 1) {
            str = "Render";
        } else if (iK == 2) {
            str = "Render&GPU";
        }
        if (XWalkEnvironment.k() == 0) {
            return string;
        }
        return (string + "\ntype:" + str) + ", sandbox: " + XWalkEnvironment.e();
    }
}
