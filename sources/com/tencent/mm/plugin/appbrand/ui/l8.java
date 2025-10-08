package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.os.RemoteException;
import android.util.Log;
import com.tencent.mm.ipcinvoker.type.IPCVoid;

/* loaded from: classes8.dex */
public final class l8 {

    /* renamed from: a */
    public static final l8 f84617a = new l8();

    /* renamed from: b */
    public static final Integer[] f84618b = {100, 200};

    public static final void b(Activity activity) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        activity.finish();
    }

    public final void a(Activity activity) {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIAccountReleaseHandler", "handleAccountRelease activity:" + activity.getComponentName() + ", stack:" + Log.getStackTraceString(new Throwable()), null);
        try {
            runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
        } catch (RemoteException unused) {
            runningAppProcessInfo = null;
        }
        if (runningAppProcessInfo != null && ym5.a.b(f84618b, Integer.valueOf(runningAppProcessInfo.importance)) && !activity.isFinishing() && !activity.isDestroyed()) {
            com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.a3.f181961b, IPCVoid.f64407d, ad.class, new k8(activity));
            return;
        }
        StringBuilder sb6 = new StringBuilder("finish directly importance[");
        sb6.append(runningAppProcessInfo != null ? runningAppProcessInfo.importance : -1);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIAccountReleaseHandler", sb6.toString(), null);
        b(activity);
    }
}
