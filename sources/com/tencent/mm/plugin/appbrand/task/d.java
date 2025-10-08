package com.tencent.mm.plugin.appbrand.task;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class d {

    /* renamed from: a */
    public static boolean f83813a;

    static {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iN = r4.H("appbrand_process_force_preload").n("appbrand_process_force_preload", 0);
        if (iN != 1) {
            m2.j("MicroMsg.AppBrandForcePreloadConfig", "[ForcePreload] storage config = [%d] != 1, buildConfig = [%b] reject (mmkv cost [%d]ms)", Integer.valueOf(iN), Boolean.FALSE, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        } else {
            m2.j("MicroMsg.AppBrandForcePreloadConfig", "[ForcePreload] storage config = [%d] == 1, accepted (mmkv cost [%d]ms)", Integer.valueOf(iN), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            f83813a = true;
        }
    }

    public static final boolean a() {
        m2.j("MicroMsg.AppBrandForcePreloadConfig", "[ForcePreload] forcePreload = [%b]", Boolean.valueOf(f83813a));
        return f83813a;
    }
}
