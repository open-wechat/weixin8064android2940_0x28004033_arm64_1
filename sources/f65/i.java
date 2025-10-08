package f65;

import android.os.Build;
import android.os.Looper;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public abstract class i {

    /* renamed from: a */
    public static final Map f226151a = new ConcurrentHashMap();

    /* renamed from: b */
    public static final Map f226152b = new HashMap();

    /* renamed from: c */
    public static boolean f226153c = false;

    /* renamed from: d */
    public static final ThreadLocal f226154d = new ThreadLocal();

    /* renamed from: e */
    public static volatile Field f226155e = null;

    /* renamed from: f */
    public static volatile Boolean f226156f = Boolean.FALSE;

    /* renamed from: g */
    public static final byte[] f226157g = new byte[0];

    /* renamed from: h */
    public static boolean f226158h = true;

    static {
        f();
    }

    public static d a() {
        d jVar;
        Field fieldE;
        ThreadLocal threadLocal = f226154d;
        d dVar = (d) threadLocal.get();
        if (dVar != null && ((HashMap) f226152b).isEmpty()) {
            return dVar;
        }
        synchronized (i.class) {
            jVar = (d) ((HashMap) f226152b).remove(Thread.currentThread());
        }
        if (dVar != null && jVar == null) {
            return dVar;
        }
        if (jVar != null) {
            d65.b.b("Vending.SchedulerProvider", "Override current scheduler: %s", jVar);
            threadLocal.set(jVar);
            return jVar;
        }
        Looper looperMyLooper = Looper.myLooper();
        boolean z16 = false;
        if (looperMyLooper != null) {
            if (f226158h) {
                try {
                } catch (Throwable th6) {
                    d65.b.b("Vending.SchedulerProvider", "Reflect looper failed: %s, continue", th6.getMessage());
                }
                if (Build.VERSION.SDK_INT < 30 || (fieldE = e()) == null) {
                    for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
                        if (!stackTraceElement.getClassName().equals("android.os.Looper") || !stackTraceElement.getMethodName().equals("loop")) {
                        }
                    }
                    d65.b.b("Vending.SchedulerProvider", "Looper is not in loop: %s", looperMyLooper);
                } else if (!((Boolean) fieldE.get(looperMyLooper)).booleanValue()) {
                    d65.b.b("Vending.SchedulerProvider", "Looper is not in loop by mInLooper flag: %s", looperMyLooper);
                }
            } else {
                d65.b.b("Vending.SchedulerProvider", "Looper valid check disabled", new Object[0]);
            }
            z16 = true;
            break;
        }
        if (z16) {
            jVar = new j(Looper.myLooper(), Looper.myLooper().toString());
            d65.b.b("Vending.SchedulerProvider", "Create single scheduler: %s", jVar);
        } else if (jVar == null) {
            d65.b.c("Vending.SchedulerProvider", "This is not a handler thread! %s", Thread.currentThread());
            return new c();
        }
        f226154d.set(jVar);
        return jVar;
    }

    public static void b(boolean z16) {
        Object[] objArr = new Object[1];
        objArr[0] = z16 ? "enabled" : "disabled";
        d65.b.b("Vending.SchedulerProvider", "Looper valid check %s", objArr);
        f226158h = z16;
    }

    public static void c(String str, d dVar) {
        nh5.a.d("Scheduler type is null", str);
        Locale locale = Locale.ENGLISH;
        String upperCase = str.toUpperCase(locale);
        Map map = f226151a;
        if (map.containsKey(upperCase)) {
            new IllegalStateException("Fatal error! Duplicate scheduler type " + str.toUpperCase(locale));
        }
        map.put(upperCase, dVar);
        if (dVar instanceof j) {
            synchronized (i.class) {
                f226152b.put(((j) dVar).f226160e.getThread(), dVar);
            }
        }
    }

    public static d d(String str) {
        nh5.a.d("Scheduler type is null", str);
        Map map = f226151a;
        Locale locale = Locale.ENGLISH;
        d dVar = (d) ((ConcurrentHashMap) map).get(str.toUpperCase(locale));
        nh5.a.d("Scheduler type not found: " + str.toUpperCase(locale), dVar);
        return dVar;
    }

    public static Field e() {
        Boolean bool;
        if (f226155e == null && !f226156f.booleanValue()) {
            synchronized (f226157g) {
                if (f226155e == null && !f226156f.booleanValue()) {
                    try {
                        Field declaredField = Looper.class.getDeclaredField("mInLoop");
                        declaredField.setAccessible(true);
                        f226155e = declaredField;
                        bool = Boolean.TRUE;
                    } catch (Throwable th6) {
                        try {
                            d65.b.b("Vending.SchedulerProvider", "Reflect looper failed: %s", th6.getMessage());
                            bool = Boolean.TRUE;
                        } catch (Throwable th7) {
                            f226156f = Boolean.TRUE;
                            throw th7;
                        }
                    }
                    f226156f = bool;
                }
            }
        }
        return f226155e;
    }

    public static synchronized void f() {
        if (f226153c) {
            return;
        }
        d65.b.b("Vending.SchedulerProvider", "SchedulerProvider provided.", new Object[0]);
        f226153c = true;
        c("Vending.UI", d.f226142a);
        c("Vending.LOGIC", d.f226143b);
        c("Vending.HEAVY_WORK", d.f226144c);
    }
}
