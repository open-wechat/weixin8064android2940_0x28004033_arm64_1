package com.tencent.mm.app;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y9;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public enum x {
    INSTANCE;


    /* renamed from: s */
    public static final String f51231s = y9.a();

    /* renamed from: t */
    public static String f51232t = null;

    /* renamed from: u */
    public static boolean f51233u = false;

    /* renamed from: v */
    public static final ArrayList f51234v = new ArrayList();

    /* renamed from: w */
    public static boolean f51235w = false;

    /* renamed from: x */
    public static final n f51236x = new n(null);

    /* renamed from: y */
    public static final ConcurrentHashMap f51237y = new ConcurrentHashMap();

    /* renamed from: e */
    public Handler f51240e;

    /* renamed from: f */
    public Runnable f51241f;

    /* renamed from: d */
    public final Handler f51239d = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    public WeakReference f51242g = null;

    /* renamed from: h */
    public WeakReference f51243h = null;

    /* renamed from: i */
    public final Set f51244i = new HashSet();

    /* renamed from: m */
    public final Set f51245m = new HashSet();

    /* renamed from: n */
    public volatile boolean f51246n = false;

    /* renamed from: o */
    public final u f51247o = new u(this, null);

    /* renamed from: p */
    public volatile boolean f51248p = false;

    /* renamed from: q */
    public boolean f51249q = false;

    x() {
    }

    public static WeakReference k() {
        ArrayMap arrayMap;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            arrayMap = (ArrayMap) declaredField.get(objInvoke);
        } catch (Exception unused) {
        }
        if (arrayMap.size() < 1) {
            return null;
        }
        for (Object obj : arrayMap.values()) {
            Class<?> cls2 = obj.getClass();
            Field declaredField2 = cls2.getDeclaredField("paused");
            declaredField2.setAccessible(true);
            if (!declaredField2.getBoolean(obj)) {
                Field declaredField3 = cls2.getDeclaredField(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                declaredField3.setAccessible(true);
                return new WeakReference((Activity) declaredField3.get(obj));
            }
        }
        return null;
    }

    public static String l() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            if (arrayMap.size() < 1) {
                return null;
            }
            for (Object obj : arrayMap.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("paused");
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                    declaredField3.setAccessible(true);
                    return ((Activity) declaredField3.get(obj)).getClass().getCanonicalName();
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static ActivityManager.RunningTaskInfo m(Context context) throws SecurityException {
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningTasks(1);
            if (runningTasks == null || runningTasks.size() <= 0) {
                return null;
            }
            return runningTasks.get(0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppForegroundDelegate", "getTopActivityTaskId Exception:%s", e16.getMessage());
            return null;
        }
    }

    public void a(l2 l2Var) {
        if (this.f51246n) {
            l2Var.onAppForeground(this.f51247o.f51191b.f51225a);
        }
        synchronized (this.f51244i) {
            ((HashSet) this.f51244i).add(l2Var);
        }
    }

    public void b(p2 p2Var) {
        synchronized (this.f51245m) {
            ((HashSet) this.f51245m).add(p2Var);
        }
    }

    public String h() {
        if (x8.K0(f51232t)) {
            f51232t = l();
        }
        return f51232t;
    }

    public WeakReference i() {
        WeakReference weakReference = this.f51243h;
        if (weakReference == null || weakReference.get() == null) {
            this.f51243h = k();
        }
        return this.f51243h;
    }

    public WeakReference j() {
        WeakReference weakReference = this.f51242g;
        if (weakReference == null || weakReference.get() == null) {
            this.f51242g = k();
        }
        return this.f51242g;
    }

    public Context n() {
        Context context;
        WeakReference weakReferenceK = k();
        if (weakReferenceK != null && (context = (Context) weakReferenceK.get()) != null) {
            return context;
        }
        WeakReference weakReferenceJ = INSTANCE.j();
        if (weakReferenceJ != null) {
            return (Activity) weakReferenceJ.get();
        }
        return null;
    }

    public boolean o() {
        return this.f51246n;
    }

    public void p(l2 l2Var) {
        synchronized (this.f51244i) {
            ((HashSet) this.f51244i).remove(l2Var);
        }
    }
}
