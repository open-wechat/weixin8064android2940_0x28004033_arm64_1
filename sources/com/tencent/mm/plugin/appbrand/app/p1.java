package com.tencent.mm.plugin.appbrand.app;

import android.app.ActivityManager;
import android.os.Build;

/* loaded from: classes8.dex */
public final class p1 implements s1 {
    @Override // com.tencent.mm.plugin.appbrand.app.s1
    public boolean a(ActivityManager.AppTask appTask) {
        boolean z16;
        kotlin.jvm.internal.o.g(appTask, "appTask");
        s1 s1Var = (Build.VERSION.SDK_INT < 29 || !a2.f70664h) ? a2.f70663g ? t1.f70931b : a2.f70662f ? v1.f70960b : w1.f70968b : u1.f70943b;
        Integer numDa = a2.da(a2.f70660d, appTask);
        if (numDa != null) {
            int iIntValue = numDa.intValue();
            t0.d dVar = a2.f70671r;
            synchronized (dVar) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandZombieTaskKiller", "zombieTask ignored Task Ids " + ph5.n0.e0(dVar, null, null, null, 0, null, null, 63, null) + " -> " + iIntValue, null);
                if (dVar.contains(Integer.valueOf(iIntValue))) {
                    return false;
                }
                z16 = false;
            }
        } else {
            z16 = false;
        }
        if (s1Var.a(appTask) || x1.f70982b.a(appTask)) {
            return true;
        }
        return z16;
    }
}
