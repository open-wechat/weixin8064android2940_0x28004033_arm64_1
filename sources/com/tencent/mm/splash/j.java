package com.tencent.mm.splash;

import android.app.Application;
import android.app.Instrumentation;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import bv4.n0;
import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.legacy.app.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import rg0.j1;

/* loaded from: classes11.dex */
public abstract class j {

    /* renamed from: c */
    public static Application f183159c;

    /* renamed from: d */
    public static String f183160d;

    /* renamed from: e */
    public static d f183161e;

    /* renamed from: f */
    public static c f183162f;

    /* renamed from: g */
    public static e f183163g;

    /* renamed from: l */
    public static w f183168l;

    /* renamed from: n */
    public static b f183170n;

    /* renamed from: p */
    public static Class f183172p;

    /* renamed from: r */
    public static Class f183174r;

    /* renamed from: a */
    public static final ArrayList f183157a = new ArrayList();

    /* renamed from: b */
    public static final ArrayList f183158b = new ArrayList();

    /* renamed from: h */
    public static final Set f183164h = new HashSet();

    /* renamed from: i */
    public static boolean f183165i = false;

    /* renamed from: j */
    public static volatile boolean f183166j = false;

    /* renamed from: k */
    public static boolean f183167k = false;

    /* renamed from: m */
    public static boolean f183169m = false;

    /* renamed from: o */
    public static f f183171o = null;

    /* renamed from: q */
    public static final Set f183173q = new HashSet();

    /* renamed from: s */
    public static final u f183175s = new u();

    /* renamed from: t */
    public static final HashSet f183176t = new HashSet();

    /* renamed from: u */
    public static final v f183177u = new i();

    public static void a() throws PackageManager.NameNotFoundException {
        d("WxSplash.Splash", "splash done, do finally things. ", new Object[0]);
        f183165i = false;
        Set set = f183164h;
        int size = ((HashSet) set).size();
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            SplashActivity splashActivity = (SplashActivity) it.next();
            d("WxSplash.Splash", "iterate splash activity %s.", splashActivity);
            splashActivity.C6();
        }
        if (size == 0) {
            d("WxSplash.Splash", "no splash activity found, so we terminate hacked activities manually.", new Object[0]);
            Iterator it5 = f183157a.iterator();
            while (it5.hasNext()) {
                h((SplashHackActivity) it5.next());
            }
        }
        d("WxSplash.Splash", "resend all %s pending message. ", Integer.valueOf(f183158b.size()));
        if (!f183166j) {
            g();
        }
        f183168l = null;
        d("WxSplash.Splash", "we need splash no more.", new Object[0]);
        synchronized (j.class) {
            f183169m = false;
        }
        u uVar = f183175s;
        if (uVar.f183204c > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - uVar.f183204c;
            if (g.f183156a) {
                uVar.a(676L, 1L, 1L);
                uVar.a(676L, 3L, jCurrentTimeMillis);
            } else {
                uVar.a(676L, 0L, 1L);
                uVar.a(676L, 2L, jCurrentTimeMillis);
            }
        }
    }

    public static boolean b() {
        boolean z16 = true;
        if ((!String.valueOf(Build.MANUFACTURER).equalsIgnoreCase("oneplus")) && ((r4) ((lf3.h) n0.c(lf3.h.class))).sa()) {
            z16 = false;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.r4.G().putInt("battery-accproclife-last-non-splash", Process.myPid());
        }
        return z16;
    }

    public static boolean c(Instrumentation instrumentation) {
        if (Object.class != instrumentation.getClass().getSuperclass()) {
            String canonicalName = instrumentation.getClass().getCanonicalName();
            if (canonicalName.startsWith("android.support.test") || canonicalName.startsWith("android.test")) {
                d("WxSplash.Splash", "android instrument test is running, do not need splash.", new Object[0]);
                return true;
            }
        }
        return false;
    }

    public static void d(String str, String str2, Object... objArr) {
        b bVar = f183170n;
        if (bVar != null) {
            ((z) bVar).getClass();
            m2.j(str, str2, objArr);
        }
    }

    public static void e(Throwable th6, String str) {
        b bVar = f183170n;
        if (bVar != null) {
            ((z) bVar).getClass();
            m2.n("WxSplash.WeChatSplash", th6, str, new Object[0]);
            if (str == null) {
                str = "";
            }
            f183175s.f183203b.add(str + "  " + Log.getStackTraceString(th6));
        }
    }

    public static Object f(Context context) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
        method.setAccessible(true);
        Object objInvoke = method.invoke(null, new Object[0]);
        if (objInvoke != null) {
            return objInvoke;
        }
        Field field = context.getClass().getField("mLoadedApk");
        field.setAccessible(true);
        Object obj = field.get(context);
        Field declaredField = obj.getClass().getDeclaredField("mActivityThread");
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    public static void g() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AssertionError("replayPendingMessages() must be run in main thread. current thread: " + Looper.myLooper() + "(tid:" + Process.myTid() + ")");
        }
        ArrayList arrayList = f183158b;
        d("WxSplash.Splash", "Gonna replay %s pending message(s).", Integer.valueOf(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            q.f183190b.handleMessage((Message) it.next());
        }
        arrayList.clear();
    }

    public static void h(SplashHackActivity splashHackActivity) throws PackageManager.NameNotFoundException {
        String str = splashHackActivity.f183150d;
        boolean z16 = false;
        if (f183162f != null) {
            m2.j("MicroMsg.PreventAccountNotReady", "eatActivity %s", str);
            if (!com.tencent.mm.legacy.app.w.a(true) && str != null) {
                if (com.tencent.mm.legacy.app.w.f64527b.contains(str)) {
                    m2.s("MicroMsg.PreventAccountNotReady", "protect this activity %s", str);
                } else {
                    try {
                        ((vg0.c) j1.p().a()).getClass();
                        ActivityInfo activityInfo = ((vg0.c) j1.p().a()).f381490c.getPackageManager().getActivityInfo(new ComponentName(a3.f181961b, str), 128);
                        if (activityInfo != null) {
                            m2.j("MicroMsg.PreventAccountNotReady", "%s info.exported = %s", str, Boolean.valueOf(activityInfo.exported));
                            if (!activityInfo.exported) {
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e16) {
                        m2.n("MicroMsg.PreventAccountNotReady", e16, "", new Object[0]);
                    }
                }
                z16 = true;
            }
        }
        if (z16) {
            splashHackActivity.finish();
            d("WxSplash.Splash", "eat activity, %s", splashHackActivity.f183150d);
        } else {
            splashHackActivity.recreate();
            d("WxSplash.Splash", "do recreate for %s", splashHackActivity.f183150d);
        }
    }

    public static void i() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("android.app.ActivityManagerNative");
            Method declaredMethod = cls.getDeclaredMethod("getDefault", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(cls, new Object[0]);
            if (objInvoke != null) {
                d("WxSplash.Splash", "getDefault %s", objInvoke);
                if (objInvoke.getClass().getCanonicalName().startsWith("com.morgoo.droidplugin")) {
                    f183175s.a(675L, 33L, 1L);
                    d("WxSplash.Splash", "found using droidplugin", new Object[0]);
                }
                if (Proxy.isProxyClass(objInvoke.getClass())) {
                    d("WxSplash.Splash", "found ActivityManager is a Proxy class, " + objInvoke.getClass(), new Object[0]);
                }
            }
        } catch (Exception e16) {
            e(e16, "validateEnvironment found some thing.");
        }
    }

    public static boolean j() {
        Handler.Callback callback;
        Throwable th6;
        boolean z16 = false;
        Message messageObtain = null;
        try {
            callback = (Handler.Callback) q.f183194f.get(q.f183190b);
        } catch (Throwable th7) {
            callback = null;
            th6 = th7;
        }
        try {
            if (callback == q.f183193e) {
                z16 = true;
            } else if (callback != null) {
                try {
                    messageObtain = Message.obtain(q.f183190b, 987654321);
                    messageObtain.obj = q.f183193e;
                    callback.handleMessage(messageObtain);
                    if (messageObtain.arg2 == 1) {
                        messageObtain.recycle();
                        z16 = true;
                    } else {
                        messageObtain.recycle();
                    }
                } catch (Throwable th8) {
                    messageObtain.recycle();
                    throw th8;
                }
            }
        } catch (Throwable th9) {
            th6 = th9;
            e(th6, "validate hack exception.");
            d("WxSplash.Splash", "double check, result: %s, last callback %s", Boolean.valueOf(z16), callback);
            return z16;
        }
        d("WxSplash.Splash", "double check, result: %s, last callback %s", Boolean.valueOf(z16), callback);
        return z16;
    }

    public static void k(Instrumentation instrumentation) {
        if (instrumentation == null) {
            throw new NullPointerException("Instrumentation original should not be null.");
        }
        if (Object.class != instrumentation.getClass().getSuperclass()) {
            u uVar = f183175s;
            uVar.a(675L, 7L, 1L);
            d("WxSplash.Splash", "Instrumentation original's super class is not Object, maybe hacked by others. orig: %s, super: %s.", instrumentation.getClass(), instrumentation.getClass().getSuperclass());
            String canonicalName = instrumentation.getClass().getCanonicalName();
            RuntimeException runtimeException = new RuntimeException("invalid environment for hack, " + instrumentation.getClass());
            if (canonicalName.startsWith(new String[]{"com.excelliance", "com.lbe", "com.beike", "com.lody", "com.doubleagent", "com.svm", "com.morgoo"}[0])) {
                uVar.a(675L, 30L, 1L);
                d("WxSplash.Splash", "invalid environment for hack, dual open.", new Object[0]);
            }
            uVar.a(675L, 0, 1L);
            throw runtimeException;
        }
    }
}
