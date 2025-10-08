package com.tencent.mm.sdk.platformtools;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.File;
import java.util.Iterator;

/* loaded from: classes9.dex */
public abstract class a3 {

    /* renamed from: a */
    public static Context f181960a = null;

    /* renamed from: b */
    public static String f181961b = "com.tencent.mm";

    /* renamed from: c */
    public static boolean f181962c = false;

    /* renamed from: d */
    public static boolean f181963d = false;

    /* renamed from: e */
    public static volatile Resources f181964e = null;

    /* renamed from: f */
    public static ActivityManager f181965f = null;

    /* renamed from: g */
    public static long f181966g = -1;

    /* renamed from: h */
    public static boolean f181967h;

    /* renamed from: i */
    public static final int[] f181968i = {-1};

    public static int a(int i16) {
        Context context = f181960a;
        Object obj = u3.j.f369215a;
        return u3.f.a(context, i16);
    }

    public static Context b() {
        return f181960a;
    }

    public static String c() {
        return f181961b + "_debugEnv";
    }

    public static SharedPreferences d() {
        Context context = f181960a;
        if (context != null) {
            return context.getSharedPreferences(e(), 0);
        }
        return null;
    }

    public static String e() {
        return f181961b + "_preferences";
    }

    public static long f() {
        com.tencent.mm.vfs.x1 x1VarM;
        long j16 = f181966g;
        long j17 = 0;
        if (j16 >= 0) {
            return j16;
        }
        try {
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(f181960a.getPackageManager().getApplicationInfo(f181961b, 0).sourceDir);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = com.tencent.mm.vfs.e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                j17 = x1VarM.f199921e;
            }
            f181966g = j17;
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMApplicationContext", th6, "", new Object[0]);
        }
        return f181966g;
    }

    public static String g() {
        return f181961b;
    }

    public static String h() {
        return com.tencent.mm.app.z.f51272c;
    }

    public static Resources i() {
        return f181964e;
    }

    public static String j(int i16) {
        return f181964e.getString(i16);
    }

    public static String k(int i16, Object... objArr) {
        return f181964e.getString(i16, objArr);
    }

    public static SharedPreferences l() {
        Context context = f181960a;
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(f181961b + "_preferences_tools", 0);
    }

    public static boolean m() {
        String str = com.tencent.mm.app.z.f51272c;
        if (str == null || str.length() == 0) {
            str = f181961b;
        }
        return str.startsWith(f181961b + ":appbrand");
    }

    public static boolean n() {
        String str = com.tencent.mm.app.z.f51272c;
        if (str == null || str.length() == 0) {
            str = f181961b;
        }
        return (f181961b + ":exdevice").equalsIgnoreCase(str);
    }

    public static boolean o() {
        int[] iArr = f181968i;
        if (iArr[0] == -1) {
            synchronized (iArr) {
                if (iArr[0] == -1) {
                    iArr[0] = new File(f181960a.getFilesDir(), ".launched").exists() ? 0 : 1;
                }
            }
        }
        return iArr[0] == 1;
    }

    public static boolean p() {
        return r(f181961b);
    }

    public static boolean q() {
        String str = com.tencent.mm.app.z.f51272c;
        if (str == null || str.length() == 0) {
            str = f181961b;
        }
        return f181961b.equals(str);
    }

    public static boolean r(String str) {
        Context context = f181960a;
        if (context != null && f181961b != null) {
            if (f181965f == null) {
                f181965f = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            }
            try {
                Iterator<ActivityManager.RunningAppProcessInfo> it = f181965f.getRunningAppProcesses().iterator();
                while (it.hasNext()) {
                    if (it.next().processName.equals(str)) {
                        return true;
                    }
                }
                return false;
            } catch (Error e16) {
                m2.e("MicroMsg.MMApplicationContext", "isMMProcessExist Error: " + e16.toString(), null);
                return false;
            } catch (Exception e17) {
                m2.e("MicroMsg.MMApplicationContext", "isMMProcessExist Exception: " + e17.toString(), null);
            }
        }
        return false;
    }

    public static boolean s() {
        String str = com.tencent.mm.app.z.f51272c;
        if (str == null || str.length() == 0) {
            str = f181961b;
        }
        return (f181961b + ":push").equalsIgnoreCase(str);
    }

    public static boolean t() {
        String str = com.tencent.mm.app.z.f51272c;
        if (str == null || str.length() == 0) {
            str = f181961b;
        }
        return (f181961b + ":sandbox").equalsIgnoreCase(str);
    }

    public static boolean u() {
        String str = com.tencent.mm.app.z.f51272c;
        m2.j("MicroMsg.MMApplicationContext", "isToolsIsolatedProcess, processName:" + str, null);
        if (str == null || str.length() == 0) {
            str = f181961b;
        }
        if (!(f181961b + ":isolated_process0").equalsIgnoreCase(str)) {
            if (!(f181961b + ":isolated_process1").equalsIgnoreCase(str)) {
                if (!(f181961b + ":isolated_process2").equalsIgnoreCase(str)) {
                    if (!str.contains(f181961b + ":xweb_sandboxed_process")) {
                        if (!str.contains(f181961b + ":xweb_sandboxed_process_ex")) {
                            if (!str.contains(f181961b + ":xweb_privileged_process")) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public static boolean v() {
        String str = com.tencent.mm.app.z.f51272c;
        if (str == null || str.length() == 0) {
            str = f181961b;
        }
        return (f181961b + ":tools").equalsIgnoreCase(str);
    }

    public static void w() {
        boolean z16;
        int[] iArr = f181968i;
        synchronized (iArr) {
            int i16 = iArr[0];
            z16 = true;
            if (i16 != -1) {
                z16 = i16 == 1;
            }
        }
        if (z16) {
            File file = new File(f181960a.getFilesDir(), ".launched");
            if (file.exists()) {
                return;
            }
            try {
                file.createNewFile();
            } catch (Throwable unused) {
            }
        }
    }

    public static void x(Context context) {
        f181960a = context;
        f181961b = context.getPackageName();
        if (context instanceof Application) {
            Application application = (Application) context;
            synchronized (i.class) {
                if (i.f182130a == null) {
                    i.f182130a = application;
                }
            }
        }
    }
}
