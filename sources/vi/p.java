package vi;

import android.app.ActivityManager;
import android.app.Application;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* loaded from: classes10.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final ActivityManager f381937a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f381938b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f381939c;

    static {
        if (!pg.d.c()) {
            throw new IllegalStateException("Matrix is NOT installed or MemoryInfoFactory is not initialized!!!");
        }
        pg.d dVarD = pg.d.d();
        kotlin.jvm.internal.o.f(dVarD, "Matrix.with()");
        Application application = dVarD.f326958b;
        Object systemService = application != null ? application.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME) : null;
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        ActivityManager activityManager = (ActivityManager) systemService;
        f381937a = activityManager;
        f381938b = activityManager.getMemoryClass();
        f381939c = activityManager.getLargeMemoryClass();
    }
}
