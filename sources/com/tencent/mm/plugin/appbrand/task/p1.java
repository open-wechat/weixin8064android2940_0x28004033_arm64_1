package com.tencent.mm.plugin.appbrand.task;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public abstract class p1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f83915a = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context] */
    public static final void a(Activity activity, di5.l task) {
        kotlin.jvm.internal.o.g(task, "task");
        LaunchInBackgroundGuard$StartActivityRequest launchInBackgroundGuard$StartActivityRequest = new LaunchInBackgroundGuard$StartActivityRequest(task.hashCode());
        f83915a.put(Integer.valueOf(task.hashCode()), task);
        Activity activity2 = activity;
        if (activity == null) {
            activity2 = a3.f181960a;
        }
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(activity2, AppBrandProcessProxyUI.class, launchInBackgroundGuard$StartActivityRequest, null, null);
    }
}
