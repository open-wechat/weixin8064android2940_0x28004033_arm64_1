package com.tencent.mm.plugin.appbrand.ui;

import android.app.ActivityManager;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class w3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f85069d;

    public w3(AppBrandDebugUI appBrandDebugUI) {
        this.f85069d = appBrandDebugUI;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
            for (Object obj : runningAppProcesses) {
                String processName = ((ActivityManager.RunningAppProcessInfo) obj).processName;
                kotlin.jvm.internal.o.f(processName, "processName");
                if (wk5.i0.w(processName, "com.tencent.mm", false)) {
                    arrayList.add(obj);
                }
            }
            ArrayList<oh5.l> arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
                arrayList2.add(new oh5.l(runningAppProcessInfo.processName, Integer.valueOf(runningAppProcessInfo.pid)));
            }
            for (oh5.l lVar : arrayList2) {
                com.tencent.mm.plugin.appbrand.utils.p4.a((String) lVar.f319907d, ((Number) lVar.f319908e).intValue(), true, true);
            }
            AppBrandDebugUI appBrandDebugUI = this.f85069d;
            if (((rd5.t0) rd5.t0.f344539d).B(new u3(appBrandDebugUI)) != null) {
                return;
            }
        }
        ((rd5.t0) rd5.t0.f344539d).B(new v3(this.f85069d));
    }
}
