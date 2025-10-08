package com.tencent.mm.sdk.platformtools;

import android.app.Activity;
import android.view.View;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public abstract class i2 {

    /* renamed from: c */
    public static final Field f182135c;

    /* renamed from: d */
    public static q3 f182136d;

    /* renamed from: e */
    public static volatile boolean f182137e;

    /* renamed from: g */
    public static final Runnable f182139g;

    /* renamed from: h */
    public static volatile Class f182140h;

    /* renamed from: i */
    public static volatile Method f182141i;

    /* renamed from: j */
    public static final Object f182142j;

    /* renamed from: a */
    public static final Map f182133a = new WeakHashMap();

    /* renamed from: b */
    public static final byte[] f182134b = new byte[0];

    /* renamed from: f */
    public static final String f182138f = Activity.class.getName();

    static {
        f182135c = null;
        f182136d = null;
        f182137e = false;
        g2 g2Var = new g2();
        f182139g = g2Var;
        if ((!vs4.c.a() && !v9.f182560b) || m2.g() > 1) {
            m2.s("MicroMsg.ListenerInstanceMonitor", "Not debug, assist or monkey env, keep disabled.", null);
        } else if (a3.q()) {
            try {
                Field declaredField = View.class.getDeclaredField("mContext");
                f182135c = declaredField;
                declaredField.setAccessible(true);
                synchronized (g2Var) {
                    if (!f182137e) {
                        q3 q3Var = new q3("ListenerInstanceMonitor");
                        f182136d = q3Var;
                        q3Var.setLogging(false);
                        f182136d.postDelayed(g2Var, 10000L);
                        f182137e = true;
                    }
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.ListenerInstanceMonitor", th6, "init failed, keep disabled.", new Object[0]);
            }
        } else {
            m2.s("MicroMsg.ListenerInstanceMonitor", "Not mm process, keep disabled.", null);
        }
        f182140h = null;
        f182141i = null;
        f182142j = new Object();
    }

    public static void a(Object obj, Activity activity, Field field, Throwable th6) {
        Annotation annotation;
        try {
            if (f182140h == null) {
                synchronized (f182142j) {
                    if (f182140h == null) {
                        f182140h = DoNotCheckLeakForActivities.class;
                        f182141i = f182140h.getDeclaredMethod("value", new Class[0]);
                    }
                }
            }
            if (!obj.getClass().isAnnotationPresent(f182140h)) {
                Method[] declaredMethods = obj.getClass().getDeclaredMethods();
                int length = declaredMethods.length;
                int i16 = 0;
                while (true) {
                    if (i16 >= length) {
                        annotation = null;
                        break;
                    }
                    Method method = declaredMethods[i16];
                    if (method.isAnnotationPresent(f182140h)) {
                        annotation = method.getAnnotation(f182140h);
                        break;
                    }
                    i16++;
                }
            } else {
                annotation = obj.getClass().getAnnotation(f182140h);
            }
            if (annotation != null) {
                Class<?> cls = activity.getClass();
                Class[] clsArr = (Class[]) f182141i.invoke(annotation, new Object[0]);
                boolean z16 = true;
                if (clsArr != null && clsArr.length > 0) {
                    int length2 = clsArr.length;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= length2) {
                            z16 = false;
                            break;
                        } else if (cls.equals(clsArr[i17])) {
                            break;
                        } else {
                            i17++;
                        }
                    }
                }
                if (z16) {
                    m2.s("MicroMsg.ListenerInstanceMonitor", "Activity %s held by %s is ignored !!", activity, obj);
                    return;
                }
            }
        } catch (Throwable th7) {
            m2.n("MicroMsg.ListenerInstanceMonitor", th7, "addHeldObjInfo", new Object[0]);
        }
        synchronized (f182134b) {
            Map map = f182133a;
            Set hashSet = (Set) ((WeakHashMap) map).get(obj);
            if (hashSet == null) {
                hashSet = new HashSet();
                ((WeakHashMap) map).put(obj, hashSet);
            }
            hashSet.add(new h2(activity, field, th6));
        }
    }

    public static void b(Object obj) throws SecurityException {
        synchronized (f182139g) {
            if (f182137e) {
                if (obj == null) {
                    return;
                }
                Throwable th6 = new Throwable();
                for (Class<?> superclass = obj.getClass(); !Object.class.equals(superclass); superclass = superclass.getSuperclass()) {
                    if (Activity.class.isAssignableFrom(superclass)) {
                        d(obj, null, th6);
                    } else if (View.class.isAssignableFrom(superclass)) {
                        e(obj, null, th6);
                    } else {
                        for (Field field : superclass.getDeclaredFields()) {
                            Class<?> type = field.getType();
                            if (Activity.class.isAssignableFrom(type)) {
                                d(obj, field, th6);
                            } else if (View.class.isAssignableFrom(type)) {
                                e(obj, field, th6);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void c(Object obj) {
        synchronized (f182139g) {
            if (f182137e) {
                if (obj == null) {
                    return;
                }
                synchronized (f182134b) {
                    ((WeakHashMap) f182133a).remove(obj);
                }
            }
        }
    }

    public static void d(Object obj, Field field, Throwable th6) throws SecurityException {
        Activity activity;
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            try {
                activity = (Activity) field.get(obj);
                if (activity == null) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        } else if (!(obj instanceof Activity)) {
            return;
        } else {
            activity = (Activity) obj;
        }
        a(obj, activity, field, th6);
    }

    public static void e(Object obj, Field field, Throwable th6) throws SecurityException {
        View view;
        Field field2 = f182135c;
        if (field == null) {
            if (!(obj instanceof View)) {
                return;
            } else {
                view = (View) obj;
            }
        } else {
            if (field2 == null) {
                return;
            }
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            try {
                view = (View) field.get(obj);
                if (view == null) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        Object obj2 = field2.get(view);
        if (obj2 instanceof Activity) {
            a(obj, (Activity) obj2, field, th6);
        }
    }
}
