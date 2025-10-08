package com.tencent.matrix.lifecycle.owners;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.tencent.matrix.lifecycle.IForegroundStatefulOwner;
import com.tencent.matrix.lifecycle.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public final class f0 {

    /* renamed from: a */
    public static String f34132a;

    /* renamed from: b */
    public static String f34133b;

    /* renamed from: c */
    public static ActivityManager f34134c;

    /* renamed from: d */
    public static ActivityInfo[] f34135d;

    /* renamed from: p */
    public static y f34147p;

    /* renamed from: u */
    public static volatile boolean f34152u;

    /* renamed from: w */
    public static String f34154w;

    /* renamed from: x */
    public static final f0 f34155x = new f0();

    /* renamed from: e */
    public static final Handler f34136e = q0.f34198f.a();

    /* renamed from: f */
    public static final Object f34137f = new Object();

    /* renamed from: g */
    public static final WeakHashMap f34138g = new WeakHashMap();

    /* renamed from: h */
    public static final WeakHashMap f34139h = new WeakHashMap();

    /* renamed from: i */
    public static final WeakHashMap f34140i = new WeakHashMap();

    /* renamed from: j */
    public static final WeakHashMap f34141j = new WeakHashMap();

    /* renamed from: k */
    public static boolean f34142k = true;

    /* renamed from: l */
    public static boolean f34143l = true;

    /* renamed from: m */
    public static final IForegroundStatefulOwner f34144m = new ProcessUILifecycleOwner$AsyncOwner() { // from class: com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner$CreatedStateOwner
        @Override // com.tencent.matrix.lifecycle.StatefulOwner, com.tencent.matrix.lifecycle.IStatefulOwner, com.tencent.matrix.lifecycle.l
        public boolean active() {
            boolean z16;
            Boolean boolValueOf;
            if (!super.active()) {
                return false;
            }
            String str = f0.f34132a;
            WeakHashMap weakHashMap = f0.f34138g;
            synchronized (weakHashMap) {
                try {
                    if (!weakHashMap.isEmpty()) {
                        Iterator it = weakHashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            Activity activity = (Activity) ((Map.Entry) it.next()).getKey();
                            if (!((activity == null || activity.isFinishing()) ? false : true)) {
                                z16 = false;
                                break;
                            }
                        }
                    }
                    z16 = true;
                    boolValueOf = Boolean.valueOf(z16);
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            return boolValueOf.booleanValue();
        }
    };

    /* renamed from: n */
    public static final IForegroundStatefulOwner f34145n = new ProcessUILifecycleOwner$AsyncOwner();

    /* renamed from: o */
    public static final IForegroundStatefulOwner f34146o = new ProcessUILifecycleOwner$AsyncOwner();

    /* renamed from: q */
    public static String f34148q = "";

    /* renamed from: r */
    public static final Runnable f34149r = d0.f34127d;

    /* renamed from: s */
    public static final oh5.g f34150s = oh5.h.a(c0.f34124d);

    /* renamed from: t */
    public static final HashSet f34151t = new HashSet();

    /* renamed from: v */
    public static String f34153v = "default";

    public static final boolean d() {
        boolean z16;
        if (f34134c == null) {
            throw new IllegalStateException("NOT initialized yet");
        }
        try {
            ActivityManager activityManager = f34134c;
            kotlin.jvm.internal.o.d(activityManager);
            List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
            kotlin.jvm.internal.o.f(appTasks, "activityManager!!.appTasks");
            ArrayList<ActivityManager.AppTask> arrayList = new ArrayList();
            for (Object obj : appTasks) {
                ActivityManager.AppTask it = (ActivityManager.AppTask) obj;
                f0 f0Var = f34155x;
                kotlin.jvm.internal.o.f(it, "it");
                ActivityManager.RecentTaskInfo taskInfo = it.getTaskInfo();
                kotlin.jvm.internal.o.f(taskInfo, "it.taskInfo");
                if (f0Var.b(taskInfo, f34132a)) {
                    arrayList.add(obj);
                }
            }
            for (ActivityManager.AppTask it5 : arrayList) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(f34132a);
                sb6.append(" task: ");
                kotlin.jvm.internal.o.f(it5, "it");
                ActivityManager.RecentTaskInfo taskInfo2 = it5.getTaskInfo();
                kotlin.jvm.internal.o.f(taskInfo2, "it.taskInfo");
                sb6.append(vi.z.a(taskInfo2));
                vi.j.c("Matrix.ProcessLifecycle", sb6.toString(), new Object[0]);
            }
            if (!arrayList.isEmpty()) {
                for (ActivityManager.AppTask it6 : arrayList) {
                    vi.j.a("Matrix.ProcessLifecycle", "hasRunningAppTask run any", new Object[0]);
                    if (Build.VERSION.SDK_INT >= 29) {
                        kotlin.jvm.internal.o.f(it6, "it");
                        z16 = it6.getTaskInfo().isRunning;
                    } else {
                        kotlin.jvm.internal.o.f(it6, "it");
                        z16 = it6.getTaskInfo().numActivities > 0;
                    }
                    if (z16) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th6) {
            vi.j.d("Matrix.ProcessLifecycle", th6, "", new Object[0]);
            return true;
        }
    }

    public final void a(lh.a listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        HashSet hashSet = f34151t;
        synchronized (hashSet) {
            hashSet.add(listener);
        }
    }

    public final boolean b(ActivityManager.RecentTaskInfo recentTaskInfo, String str) {
        Intent intent = recentTaskInfo.baseIntent;
        kotlin.jvm.internal.o.f(intent, "this.baseIntent");
        return e(intent.getComponent(), str) || e(recentTaskInfo.origActivity, str) || e(recentTaskInfo.baseActivity, str) || e(recentTaskInfo.topActivity, str);
    }

    public final void c() {
        if (f34140i.isEmpty() && f34142k) {
            f34143l = true;
            IForegroundStatefulOwner iForegroundStatefulOwner = f34146o;
            if (iForegroundStatefulOwner == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.AsyncOwner");
            }
            ((ProcessUILifecycleOwner$AsyncOwner) iForegroundStatefulOwner).turnOffAsync();
        }
    }

    public final boolean e(ComponentName componentName, String str) {
        ActivityInfo activityInfo;
        String str2;
        if (componentName == null || (!kotlin.jvm.internal.o.b(componentName.getPackageName(), f34133b))) {
            return false;
        }
        if (f34135d == null) {
            return true;
        }
        HashMap map = (HashMap) ((oh5.n) f34150s).getValue();
        String className = componentName.getClassName();
        kotlin.jvm.internal.o.f(className, "component.className");
        Object obj = map.get(className);
        if (obj == null) {
            ActivityInfo[] activityInfoArr = f34135d;
            kotlin.jvm.internal.o.d(activityInfoArr);
            int length = activityInfoArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    activityInfo = null;
                    break;
                }
                activityInfo = activityInfoArr[i16];
                if (kotlin.jvm.internal.o.b(activityInfo.name, componentName.getClassName())) {
                    break;
                }
                i16++;
            }
            if (activityInfo == null) {
                vi.j.b("Matrix.ProcessLifecycle", "got task info not appeared in package manager " + activityInfo, new Object[0]);
                str2 = f34133b;
                kotlin.jvm.internal.o.d(str2);
            } else {
                str2 = activityInfo.processName;
            }
            obj = str2;
            kotlin.jvm.internal.o.f(obj, "if (info == null) {\n    \u2026processName\n            }");
            map.put(className, obj);
        }
        return kotlin.jvm.internal.o.b(str, (String) obj);
    }

    public final Map f() {
        HashMap map = new HashMap();
        Runtime.getRuntime().gc();
        Set setEntrySet = f34141j.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "destroyedActivities.entries");
        Object[] array = setEntrySet.toArray(new Map.Entry[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        for (Map.Entry entry : (Map.Entry[]) array) {
            Activity activity = (Activity) entry.getKey();
            if (activity != null) {
                String simpleName = activity.getClass().getSimpleName();
                Object obj = map.get(simpleName);
                if (obj == null) {
                    obj = 0;
                    map.put(simpleName, obj);
                }
                map.put(simpleName, Integer.valueOf(((Number) obj).intValue() + 1));
            }
        }
        return map;
    }

    public final void g(String str) {
        vi.j.c("Matrix.ProcessLifecycle", "[setCurrentFragmentName] fragmentName: " + str, new Object[0]);
        f34154w = str;
        if (str != null) {
            f34153v = str;
        } else {
            f34153v = "?";
        }
    }

    public final void h(y yVar) {
        f34147p = yVar;
        if (yVar == null || !f34146o.active() || TextUtils.isEmpty(f34148q)) {
            return;
        }
        ((com.tencent.matrix.lifecycle.supervisor.w) yVar).a(f34148q, "");
    }
}
