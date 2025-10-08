package com.tencent.matrix.lifecycle.owners;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Process;
import android.util.ArrayMap;
import com.tencent.matrix.lifecycle.StatefulOwner;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u001d\"B\t\b\u0002\u00a2\u0006\u0004\b \u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0003J\u0016\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0083\u0004\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u00a8\u0006#"}, d2 = {"Lcom/tencent/matrix/lifecycle/owners/ForegroundServiceLifecycleOwner;", "Lcom/tencent/matrix/lifecycle/StatefulOwner;", "Loh5/f0;", "inject", "Landroid/content/Context;", "context", "", "enable", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "hasForegroundService", "", "TAG", "Ljava/lang/String;", "", "CREATE_SERVICE", "I", "STOP_SERVICE", "Ljava/lang/reflect/Field;", "fieldServicemActivityManager", "Ljava/lang/reflect/Field;", "Landroid/app/ActivityManager;", "activityManager", "Landroid/app/ActivityManager;", "Landroid/util/ArrayMap;", "ActivityThreadmServices", "Landroid/util/ArrayMap;", "Landroid/os/Handler;", "ActivityThreadmH", "Landroid/os/Handler;", "Lcom/tencent/matrix/lifecycle/owners/d;", "fgServiceHandler", "Lcom/tencent/matrix/lifecycle/owners/d;", "<init>", "()V", "com/tencent/matrix/lifecycle/owners/i", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes11.dex */
public final class ForegroundServiceLifecycleOwner extends StatefulOwner {
    private static Handler ActivityThreadmH = null;
    private static ArrayMap<?, ?> ActivityThreadmServices = null;
    private static final int CREATE_SERVICE = 114;
    public static final ForegroundServiceLifecycleOwner INSTANCE = new ForegroundServiceLifecycleOwner();
    private static final int STOP_SERVICE = 116;
    private static final String TAG = "Matrix.lifecycle.FgService";
    private static ActivityManager activityManager;
    private static d fgServiceHandler;
    private static final Field fieldServicemActivityManager;

    static {
        Field declaredField;
        try {
            declaredField = Class.forName("android.app.Service").getDeclaredField("mActivityManager");
            declaredField.setAccessible(true);
        } catch (Throwable th6) {
            vi.j.d(TAG, th6, "", new Object[0]);
            declaredField = null;
        }
        fieldServicemActivityManager = declaredField;
    }

    private ForegroundServiceLifecycleOwner() {
        super(false, 1, null);
    }

    private final void inject() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Field declaredField = cls.getDeclaredField("mH");
            declaredField.setAccessible(true);
            Method it = cls.getMethod("currentActivityThread", new Class[0]);
            kotlin.jvm.internal.o.f(it, "it");
            it.setAccessible(true);
            Object objInvoke = it.invoke(null, new Object[0]);
            Field it5 = cls.getDeclaredField("mServices");
            kotlin.jvm.internal.o.f(it5, "it");
            it5.setAccessible(true);
            ActivityThreadmServices = (ArrayMap) it5.get(objInvoke);
            Object obj = declaredField.get(objInvoke);
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.os.Handler");
            }
            ActivityThreadmH = (Handler) obj;
            Field declaredField2 = Handler.class.getDeclaredField("mCallback");
            declaredField2.setAccessible(true);
            Handler.Callback callback = (Handler.Callback) declaredField2.get(ActivityThreadmH);
            declaredField2.set(ActivityThreadmH, new i(callback));
            StringBuilder sb6 = new StringBuilder("origin is ");
            sb6.append(callback != null ? callback.getClass().getName() : null);
            vi.j.c(TAG, sb6.toString(), new Object[0]);
        } catch (Throwable th6) {
            vi.j.d(TAG, th6, "", new Object[0]);
        }
    }

    public final boolean hasForegroundService() {
        boolean z16;
        d dVar;
        ActivityManager activityManager2 = activityManager;
        if (activityManager2 == null) {
            throw new IllegalStateException("NOT initialized yet");
        }
        boolean z17 = true;
        try {
            kotlin.jvm.internal.o.d(activityManager2);
            List<ActivityManager.RunningServiceInfo> runningServices = activityManager2.getRunningServices(Integer.MAX_VALUE);
            kotlin.jvm.internal.o.f(runningServices, "activityManager!!.getRun\u2026ngServices(Int.MAX_VALUE)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : runningServices) {
                ActivityManager.RunningServiceInfo runningServiceInfo = (ActivityManager.RunningServiceInfo) obj;
                if (runningServiceInfo.uid == Process.myUid() && runningServiceInfo.pid == Process.myPid()) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((ActivityManager.RunningServiceInfo) it.next()).foreground) {
                        z16 = true;
                        break;
                    }
                }
            }
        } catch (Throwable th6) {
            vi.j.d(TAG, th6, "", new Object[0]);
        }
        z16 = false;
        if (!z16 && (dVar = fgServiceHandler) != null) {
            synchronized (dVar.a()) {
                if (!dVar.a().isEmpty()) {
                    dVar.a().clear();
                    vi.j.c(TAG, "clear done, should turn OFF", new Object[0]);
                } else {
                    z17 = false;
                }
            }
            if (z17) {
                vi.j.c(TAG, "fix clear: do turn OFF", new Object[0]);
                INSTANCE.turnOff();
            }
        }
        return z16;
    }

    public final void init(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        activityManager = (ActivityManager) systemService;
        if (z16) {
            inject();
        } else {
            vi.j.c(TAG, "disabled", new Object[0]);
        }
    }
}
