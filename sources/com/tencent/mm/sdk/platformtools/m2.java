package com.tencent.mm.sdk.platformtools;

import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class m2 {

    /* renamed from: a */
    public static int f182328a = 6;

    /* renamed from: c */
    public static String f182330c;

    /* renamed from: b */
    public static o2 f182329b = new r2(null);

    /* renamed from: d */
    public static final Map f182331d = new HashMap();

    public static void a() {
        o2 o2Var = f182329b;
        if (o2Var != null) {
            o2Var.appenderClose();
            Map map = f182331d;
            ((HashMap) map).size();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((HashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Map.Entry) it.next()).getKey());
            }
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                String str = (String) listIterator.next();
                Map map2 = f182331d;
                synchronized (map2) {
                    if (f182329b != null && ((HashMap) map2).containsKey(str)) {
                        p2 p2Var = (p2) ((HashMap) map2).remove(str);
                        f182329b.releaseXlogInstance(str);
                        p2Var.f182418a = 0L;
                    }
                }
            }
        }
    }

    public static void b() {
        o2 o2Var = f182329b;
        if (o2Var != null) {
            o2Var.appenderFlush(0L, false);
            Iterator it = ((HashMap) f182331d).entrySet().iterator();
            while (it.hasNext()) {
                p2 p2Var = (p2) ((Map.Entry) it.next()).getValue();
                p2Var.getClass();
                o2 o2Var2 = f182329b;
                if (o2Var2 != null) {
                    long j16 = p2Var.f182418a;
                    if (j16 != 0) {
                        o2Var2.appenderFlush(j16, false);
                    }
                }
            }
        }
    }

    public static void c() {
        o2 o2Var = f182329b;
        if (o2Var != null) {
            o2Var.appenderFlush(0L, true);
        }
    }

    public static void d(String str, String str2) {
        e(str, str2, null);
    }

    public static void e(String str, String str2, Object... objArr) {
        o2 o2Var = f182329b;
        if (o2Var == null || o2Var.getLogLevel(0L) > 4) {
            return;
        }
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(Locale.CHINA, str2, objArr);
        }
        if (str2 == null) {
            str2 = "";
        }
        f182329b.logE(0L, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str2);
    }

    public static void f(String str, String str2, Object... objArr) {
        o2 o2Var = f182329b;
        if (o2Var == null || o2Var.getLogLevel(0L) > 5) {
            return;
        }
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(Locale.CHINA, str2, objArr);
        }
        f182329b.logF(0L, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str2);
    }

    public static int g() {
        o2 o2Var = f182329b;
        if (o2Var != null) {
            return o2Var.getLogLevel(0L);
        }
        return 6;
    }

    public static String h() {
        if (f182330c == null) {
            StringBuilder sb6 = new StringBuilder();
            try {
                sb6.append("VERSION.RELEASE:[" + Build.VERSION.RELEASE);
                sb6.append("] VERSION.CODENAME:[" + Build.VERSION.CODENAME);
                sb6.append("] VERSION.INCREMENTAL:[" + Build.VERSION.INCREMENTAL);
                sb6.append("] BOARD:[" + Build.BOARD);
                sb6.append("] DEVICE:[" + Build.DEVICE);
                sb6.append("] DISPLAY:[" + Build.DISPLAY);
                sb6.append("] FINGERPRINT:[" + Build.FINGERPRINT);
                sb6.append("] HOST:[" + Build.HOST);
                sb6.append("] MANUFACTURER:[" + Build.MANUFACTURER);
                sb6.append("] MODEL:[" + Build.MODEL);
                sb6.append("] PRODUCT:[" + Build.PRODUCT);
                sb6.append("] TAGS:[" + Build.TAGS);
                sb6.append("] TYPE:[" + Build.TYPE);
                sb6.append("] USER:[" + Build.USER + "]");
            } catch (Throwable th6) {
                n("MicroMsg.SDK.Log", th6, "", new Object[0]);
            }
            f182330c = sb6.toString();
        }
        return f182330c;
    }

    public static void i(String str, String str2) {
        j(str, str2, null);
    }

    public static void j(String str, String str2, Object... objArr) {
        o2 o2Var = f182329b;
        if (o2Var == null || o2Var.getLogLevel(0L) > 2) {
            return;
        }
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(Locale.CHINA, str2, objArr);
        }
        if (str2 == null) {
            str2 = "";
        }
        f182329b.logI(0L, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str2);
    }

    public static boolean k() {
        return g() <= 1;
    }

    public static p2 l(int i16, int i17, String str, String str2, String str3, int i18) {
        Map map = f182331d;
        synchronized (map) {
            if (((HashMap) map).containsKey(str3)) {
                return (p2) ((HashMap) map).get(str3);
            }
            p2 p2Var = new p2(i16, i17, str, str2, str3, i18, null);
            ((HashMap) map).put(str3, p2Var);
            return p2Var;
        }
    }

    public static void m(String str, String str2, Object... objArr) {
        o2 o2Var = f182329b;
        if (o2Var == null || o2Var.getLogLevel(0L) > 1) {
            return;
        }
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(Locale.CHINA, str2, objArr);
        }
        if (str2 == null) {
            str2 = "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str2);
        sb6.append("  ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        f182329b.logI(0L, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), sb6.toString());
    }

    public static void n(String str, Throwable th6, String str2, Object... objArr) {
        o2 o2Var = f182329b;
        if (o2Var == null || o2Var.getLogLevel(0L) > 4) {
            return;
        }
        String str3 = (objArr == null || objArr.length == 0) ? str2 : String.format(Locale.CHINA, str2, objArr);
        if (str3 == null) {
            str3 = "";
        }
        f182329b.logE(0L, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str3 + "  " + Log.getStackTraceString(th6));
    }

    public static void o(String str, String str2, Object... objArr) {
        o2 o2Var = f182329b;
        if (o2Var == null || o2Var.getLogLevel(0L) > 2) {
            return;
        }
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(Locale.CHINA, str2, objArr);
        }
        if (str2 == null) {
            str2 = "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str2);
        sb6.append("  ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        f182329b.logI(0L, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), sb6.toString());
    }

    public static void p(String str, Throwable th6, String str2, Object... objArr) {
        o2 o2Var = f182329b;
        if (o2Var == null || o2Var.getLogLevel(0L) > 4) {
            return;
        }
        String str3 = (objArr == null || objArr.length == 0) ? str2 : String.format(Locale.CHINA, str2, objArr);
        if (str3 == null) {
            str3 = "";
        }
        f182329b.logW(0L, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str3 + "  " + Log.getStackTraceString(th6));
    }

    public static o2 q(o2 o2Var) {
        final ArrayList arrayList;
        o2 o2Var2 = f182329b;
        f182329b = o2Var;
        if (o2Var2 instanceof r2) {
            r2 r2Var = (r2) o2Var2;
            synchronized (r2Var.f182461c) {
                if (o2Var != null) {
                    if (!(o2Var instanceof r2)) {
                        r2Var.f182460b = o2Var;
                    }
                }
                arrayList = r2Var.f182459a;
                r2Var.f182459a = null;
            }
            if (arrayList != null) {
                ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.sdk.platformtools.m2$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            q2 q2Var = (q2) it.next();
                            int i16 = q2Var.f182441a;
                            m2.j("PendingLogs", String.format(Locale.ENGLISH, "[%s][%s][%s] [:%s]%s", i16 == 2 ? "I" : i16 == 4 ? ExifInterface.LONGITUDE_WEST : i16 == 4 ? ExifInterface.LONGITUDE_EAST : "D", q2.f182440f.format(new Date(q2Var.f182443c)), q2Var.f182442b, Long.valueOf(q2Var.f182444d), q2Var.f182445e), null);
                        }
                    }
                });
            }
        }
        return o2Var2;
    }

    public static void r(String str, String str2) {
        s(str, str2, null);
    }

    public static void s(String str, String str2, Object... objArr) {
        o2 o2Var = f182329b;
        if (o2Var == null || o2Var.getLogLevel(0L) > 3) {
            return;
        }
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(Locale.CHINA, str2, objArr);
        }
        if (str2 == null) {
            str2 = "";
        }
        f182329b.logW(0L, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str2);
    }

    public static void q(String str, Throwable th6, String str2, Object... objArr) {
        o2 o2Var = f182329b;
        if (o2Var == null || o2Var.getLogLevel(0L) > 4) {
            return;
        }
        String str3 = (objArr == null || objArr.length == 0) ? str2 : String.format(Locale.CHINA, str2, objArr);
        if (str3 == null) {
            str3 = "";
        }
        f182329b.logI(0L, str, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str3 + "  " + Log.getStackTraceString(th6));
    }
}
