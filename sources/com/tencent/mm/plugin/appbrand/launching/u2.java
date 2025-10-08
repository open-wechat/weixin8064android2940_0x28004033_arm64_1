package com.tencent.mm.plugin.appbrand.launching;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.wcdb.core.Database;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class u2 {
    public u2(kotlin.jvm.internal.i iVar) {
    }

    public static boolean a(u2 u2Var, String appId, boolean z16, AppBrandSysConfigWC sysConfigWC, long j16, int i16, Object obj) {
        Future future;
        Future future2;
        String str;
        StringBuilder sb6;
        if ((i16 & 8) != 0) {
            j16 = Database.DictDefaultMatchValue;
        }
        u2Var.getClass();
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(sysConfigWC, "sysConfigWC");
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        s2 s2Var = new s2(c0Var, appId, z16, sysConfigWC);
        Map map = v2.f80381i;
        if (map instanceof ConcurrentHashMap) {
            future2 = (Future) ((ConcurrentHashMap) map).computeIfAbsent(appId, new t2(s2Var));
        } else {
            synchronized (map) {
                future = (Future) ((ConcurrentHashMap) map).get(appId);
                if (future == null) {
                    Object objInvoke = s2Var.invoke();
                    de5.c cVar = (de5.c) objInvoke;
                    kotlin.jvm.internal.o.d(cVar);
                    ((ConcurrentHashMap) map).put(appId, cVar);
                    future = (Future) objInvoke;
                }
            }
            future2 = future;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchKVStorageTransferProcess", "waitForTransferCompleted for appId:" + appId + ", hasCreatedNewTask:" + c0Var.f292771d, null);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zBooleanValue = false;
        try {
            try {
                Boolean bool = (Boolean) future2.get(j16, TimeUnit.MILLISECONDS);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                str = "MicroMsg.AppBrand.AppLaunchKVStorageTransferProcess";
                sb6 = new StringBuilder("waitForTransferCompleted for appId:");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AppLaunchKVStorageTransferProcess", "waitForTransferCompleted get exception:" + e16, null);
                str = "MicroMsg.AppBrand.AppLaunchKVStorageTransferProcess";
                sb6 = new StringBuilder("waitForTransferCompleted for appId:");
            }
            sb6.append(appId);
            sb6.append(", hasCreatedNewTask:");
            sb6.append(c0Var.f292771d);
            sb6.append(", completed cost:");
            sb6.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb6.append("ms");
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            return zBooleanValue;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchKVStorageTransferProcess", "waitForTransferCompleted for appId:" + appId + ", hasCreatedNewTask:" + c0Var.f292771d + ", completed cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", null);
            throw th6;
        }
    }
}
