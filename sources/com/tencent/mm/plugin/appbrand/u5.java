package com.tencent.mm.plugin.appbrand;

import android.os.Looper;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.autogen.mmdata.rpt.WeAppInitLagMonitorStruct;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import java.util.LinkedHashMap;

/* loaded from: classes8.dex */
public final class u5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final u5 f84053d = new u5();

    @Override // java.lang.Runnable
    public final void run() {
        fl.h hVar;
        k6 k6Var;
        QualitySessionRuntime qualitySessionRuntimeA;
        try {
            LinkedHashMap linkedHashMap = l.f79340b;
            synchronized (linkedHashMap) {
                hVar = null;
                k6Var = linkedHashMap.isEmpty() ? null : (k6) linkedHashMap.values().toArray()[linkedHashMap.size() - 1];
            }
            if (k6Var == null || (qualitySessionRuntimeA = com.tencent.mm.plugin.appbrand.report.quality.c.a(k6Var)) == null) {
                return;
            }
            String strE = si.f.e(Looper.getMainLooper().getThread().getStackTrace());
            WeAppInitLagMonitorStruct weAppInitLagMonitorStruct = new WeAppInitLagMonitorStruct();
            weAppInitLagMonitorStruct.f59372d = weAppInitLagMonitorStruct.b("AppId", k6Var.f70470m, true);
            weAppInitLagMonitorStruct.f59373e = qualitySessionRuntimeA.f83047i;
            int i16 = qualitySessionRuntimeA.f83044f;
            if (i16 == 1) {
                hVar = fl.h.release;
            } else if (i16 == 2) {
                hVar = fl.h.debug;
            } else if (i16 == 3) {
                hVar = fl.h.demo;
            }
            weAppInitLagMonitorStruct.f59374f = hVar;
            weAppInitLagMonitorStruct.f59375g = qualitySessionRuntimeA.f83045g;
            weAppInitLagMonitorStruct.f59376h = qualitySessionRuntimeA.f83046h;
            weAppInitLagMonitorStruct.f59377i = weAppInitLagMonitorStruct.b("InstanceId", qualitySessionRuntimeA.f83042d, true);
            weAppInitLagMonitorStruct.f59378j = weAppInitLagMonitorStruct.b("ProcessName", com.tencent.mm.app.z.f51272c, true);
            weAppInitLagMonitorStruct.f59379k = weAppInitLagMonitorStruct.b("ThreadName", FlattProperty.PROC_MM, true);
            weAppInitLagMonitorStruct.f59380l = weAppInitLagMonitorStruct.b("Stack", strE, true);
            weAppInitLagMonitorStruct.f59381m = weAppInitLagMonitorStruct.b("StackID", com.tencent.mm.sdk.platformtools.z2.a(strE), true);
            weAppInitLagMonitorStruct.f59382n = ((Number) ((oh5.n) v5.f85392c).getValue()).longValue();
            weAppInitLagMonitorStruct.k();
        } catch (Exception unused) {
        }
    }
}
