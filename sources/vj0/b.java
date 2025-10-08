package vj0;

import android.content.Context;
import android.os.Environment;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c9;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.io.File;
import kl0.q0;

/* loaded from: classes11.dex */
public abstract class b {

    /* renamed from: a */
    public static final String[] f383352a = {null};

    /* renamed from: b */
    public static final String[] f383353b = {null};

    /* renamed from: c */
    public static final String[] f383354c = {null};

    /* renamed from: d */
    public static final String[] f383355d = {null};

    /* renamed from: e */
    public static final r6[] f383356e = {null};

    public static synchronized String A() {
        return D() + "Handler/";
    }

    public static synchronized String B() {
        return D() + "MixAudio/";
    }

    public static synchronized String C() {
        return D() + "newyear/";
    }

    public static synchronized String D() {
        return f0() + "/MicroMsg/";
    }

    public static synchronized String E() {
        return D() + "preloadedRes/";
    }

    public static synchronized String F() {
        return D() + "recovery/";
    }

    public static synchronized String G() {
        return D() + "share/";
    }

    public static synchronized String H() {
        return G() + "upload_cache/";
    }

    public static synchronized String I() {
        return D() + "sns_ad_landingpages/";
    }

    public static synchronized String J() {
        return D() + "SQLTrace/";
    }

    public static synchronized String K() {
        return D() + "temp_video_cache";
    }

    public static synchronized String L() {
        return ((String) c0().f225778a) + "/image/";
    }

    public static synchronized String M() {
        return D() + "tracedog/";
    }

    public static synchronized String N() {
        return D() + "vproxy/";
    }

    public static synchronized String O() {
        return D() + "vusericon/";
    }

    public static synchronized String P() {
        return D() + "wagamefiles/";
    }

    public static synchronized String Q() {
        return D() + "wallet/";
    }

    public static synchronized String R() {
        return D() + "WebviewCache/";
    }

    public static synchronized String S() {
        return D() + "wepkg/";
    }

    public static synchronized String T() {
        return D() + "wxacache/";
    }

    public static synchronized String U() {
        return D() + "wxafiles/";
    }

    public static synchronized String V() {
        return D() + "wxanewfiles/";
    }

    public static synchronized String W() {
        return D() + "wxvideocache/";
    }

    public static synchronized String X() {
        return D() + "wxvideotmp/";
    }

    public static synchronized String Y() {
        String[] strArr;
        strArr = f383352a;
        if (strArr[0] == null) {
            Context context = a3.f181960a;
            if (context == null) {
                throw new RuntimeException("MMApplicationContext not initialized.");
            }
            strArr[0] = context.getFilesDir().getParentFile().getAbsolutePath() + "/";
        }
        return strArr[0];
    }

    public static synchronized String Z() {
        String[] strArr;
        strArr = f383354c;
        if (strArr[0] == null) {
            strArr[0] = a3.u() ? "/sdcard" : Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        return strArr[0];
    }

    public static synchronized String a() {
        return D() + "crash/";
    }

    public static synchronized String a0() {
        File file;
        String canonicalPath;
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        if (externalStoragePublicDirectory != null) {
            file = new File(externalStoragePublicDirectory, d0());
            if (!file.isDirectory()) {
                file.mkdirs();
            }
        } else {
            File file2 = new File(e0(), "Pictures/".concat(d0()));
            file = (file2.exists() || file2.mkdirs()) ? file2 : new File(b());
        }
        StringBuilder sb6 = new StringBuilder("get camera path by");
        sb6.append(externalStoragePublicDirectory != null ? " Environment: " : " Context: ");
        sb6.append(file.getAbsolutePath());
        m2.j("MicroMsg.CConstants", sb6.toString(), null);
        try {
            canonicalPath = file.getCanonicalPath();
            m2.j("MicroMsg.CConstants", "canonical=" + canonicalPath, null);
        } catch (Throwable unused) {
            return file.getAbsolutePath() + "/";
        }
        return canonicalPath + "/";
    }

    public static synchronized String b() {
        return Z() + "/tencent/MicroMsg/" + d0();
    }

    public static synchronized String b0() {
        File file;
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
        if (externalStoragePublicDirectory != null) {
            file = new File(externalStoragePublicDirectory, d0());
        } else {
            File file2 = new File(e0(), "DCIM/".concat(d0()));
            file = (file2.exists() || file2.mkdirs()) ? file2 : new File(b());
        }
        try {
        } catch (Throwable unused) {
            return file.getAbsolutePath() + "/";
        }
        return file.getCanonicalPath() + "/";
    }

    public static synchronized String c() {
        return Z() + "/tencent/MicroMsg/";
    }

    public static synchronized f4.d c0() {
        File externalCacheDir;
        boolean z16;
        File file;
        Context context = a3.f181960a;
        if (context == null) {
            throw new RuntimeException("MMApplicationContext not initialized.");
        }
        try {
            externalCacheDir = context.getExternalCacheDir();
        } catch (Throwable th6) {
            m2.e("MicroMsg.CConstants", "getExternalCacheDir err: " + th6.getMessage(), null);
            ((q0) ((g) n0.c(g.class))).aa(th6);
            externalCacheDir = null;
        }
        if (externalCacheDir == null) {
            throw new IllegalStateException("getExternalCacheDir null");
        }
        if (!externalCacheDir.exists() && !externalCacheDir.mkdirs()) {
            throw new IllegalStateException("getExternalCacheDir not exists");
        }
        ((q0) ((g) n0.c(g.class))).da();
        z16 = false;
        if (externalCacheDir == null) {
            if (a3.u()) {
                file = Environment.getExternalStorageDirectory();
                if (file == null) {
                    file = new File("/sdcard/");
                }
            } else {
                file = new File("/sdcard/");
                z16 = true;
            }
            File file2 = new File(file, "Android/data/" + a3.f181961b + "/cache");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            externalCacheDir = file2;
        }
        try {
        } catch (Throwable unused) {
            return new f4.d(externalCacheDir.getAbsolutePath(), Boolean.valueOf(z16));
        }
        return new f4.d(externalCacheDir.getCanonicalPath(), Boolean.valueOf(z16));
    }

    public static synchronized String d() {
        return e() + "appbrand_pkgs_temp_download_cache/";
    }

    public static synchronized String d0() {
        String str = d9.f182035a;
        c9 c9Var = ga5.a.f236988a;
        String str2 = e() + ".camdir.use.WeChat/";
        String str3 = e() + ".camdir.use.WeiXin/";
        if (new File(str2).exists()) {
            return "WeChat/";
        }
        if (new File(str3).exists()) {
            return "WeiXin/";
        }
        if (k2.d().equals("zh_CN")) {
            try {
                new File(str3).createNewFile();
            } catch (Throwable th6) {
                m2.n("MicroMsg.CConstants", th6, "[-] Fail to create weixin camera dir marker.", new Object[0]);
            }
            return "WeiXin/";
        }
        try {
            new File(str2).createNewFile();
        } catch (Throwable th7) {
            m2.n("MicroMsg.CConstants", th7, "[-] Fail to create wechat camera dir marker.", new Object[0]);
        }
        return "WeChat/";
    }

    public static synchronized String e() {
        String str;
        str = Y() + "MicroMsg/";
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    public static synchronized String e0() {
        String absolutePath;
        String str = f383355d[0];
        if (str != null) {
            return str;
        }
        f4.d dVarC0 = c0();
        String str2 = (String) dVarC0.f225778a;
        Boolean bool = (Boolean) dVarC0.f225779b;
        File parentFile = new File(str2).getParentFile();
        try {
            absolutePath = parentFile.getCanonicalPath();
        } catch (Throwable unused) {
            absolutePath = parentFile.getAbsolutePath();
        }
        if (a3.u() || !bool.booleanValue()) {
            f383355d[0] = absolutePath;
            String[] strArr = f383353b;
            if (strArr[0] == null) {
                strArr[0] = absolutePath;
            }
        }
        return absolutePath;
    }

    public static synchronized String f() {
        return e() + "appbrand/srcache/";
    }

    public static synchronized String f0() {
        String str = f383353b[0];
        if (str != null) {
            return str;
        }
        return e0();
    }

    public static synchronized String g() {
        return e() + "appbrand/pkg/";
    }

    public static synchronized String g0() {
        return D() + "watchdog/";
    }

    public static synchronized String h() {
        return Y() + "files/public/";
    }

    public static synchronized String h0() {
        return D() + "xlog";
    }

    public static synchronized String i() {
        return D() + "appbrand/";
    }

    public static r6 i0(String str) {
        r6[] r6VarArr = f383356e;
        if (r6VarArr[0] == null) {
            synchronized (r6VarArr) {
                if (r6VarArr[0] == null) {
                    r6VarArr[0] = new r6(r6.j(a3.f181960a.getCacheDir()), "temp");
                }
            }
        }
        r6 r6Var = r6VarArr[0];
        if (str != null) {
            r6Var = new r6(r6Var, str);
        }
        r6Var.H();
        return r6Var;
    }

    public static synchronized String j() {
        return D() + "avatar/";
    }

    public static synchronized String k() {
        return D() + "browser/";
    }

    public static synchronized String l() {
        return D() + "Cache/";
    }

    public static synchronized String m() {
        if (f0().equals(e0())) {
            return a0();
        }
        m2.s("MicroMsg.CConstants", "use legacy sdcard camera path", null);
        return b();
    }

    public static synchronized String n() {
        return D() + "card/";
    }

    public static synchronized String o() {
        return D() + "CDNTemp/";
    }

    public static synchronized String p() {
        return D() + "CheckResUpdate/";
    }

    public static synchronized String q() {
        return D() + "crash/";
    }

    public static synchronized String r() {
        if (f0().equals(e0())) {
            return b0();
        }
        return b();
    }

    public static synchronized String s() {
        return D() + "diskcache/";
    }

    public static synchronized String t() {
        return D() + "Download/";
    }

    public static synchronized String u() {
        return D() + "egg_spring/";
    }

    public static synchronized String v() {
        return D() + "exdevice/";
    }

    public static synchronized String w() {
        return D() + "FailMsgFileCache/";
    }

    public static synchronized String x() {
        return D() + "favoffline/";
    }

    public static synchronized String y() {
        return D() + "fts/";
    }

    public static synchronized String z() {
        return D() + "Game/";
    }
}
