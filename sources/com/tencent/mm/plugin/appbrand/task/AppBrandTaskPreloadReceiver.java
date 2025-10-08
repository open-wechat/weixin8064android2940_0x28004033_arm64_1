package com.tencent.mm.plugin.appbrand.task;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public class AppBrandTaskPreloadReceiver extends BroadcastReceiver {
    public static void a(String str, Intent intent) {
        v0 v0Var;
        v0 v0Var2;
        r5 r5Var;
        if (intent == null) {
            m2.e("MicroMsg.AppBrandTaskPreloadReceiver", "[PreloadProfile][%s] Receiver get NULL intent", str);
            return;
        }
        intent.setExtrasClassLoader(AppBrandPreloadProfiler.class.getClassLoader());
        int intExtra = intent.getIntExtra("EXTRA_KEY_LEVEL", 2);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long longExtra = intent.getLongExtra("EXTRA_KEY_TRIGGER_TIME", -1L);
        AppBrandPreloadProfiler appBrandPreloadProfiler = (AppBrandPreloadProfiler) intent.getParcelableExtra("preloadProfiler");
        LuggageServiceType.f29141d.getClass();
        LuggageServiceType luggageServiceType = LuggageServiceType.values()[intent.getIntExtra("Luggage.LuggageServiceType", 2)];
        LuggageServiceType luggageServiceType2 = LuggageServiceType.f29144g;
        v0 v0Var3 = v0.NIL;
        if (luggageServiceType == luggageServiceType2) {
            v0Var2 = v0Var3;
        } else {
            if (luggageServiceType == LuggageServiceType.f29143f) {
                v0Var = v0.WAGAME;
            } else {
                if (luggageServiceType != LuggageServiceType.f29142e) {
                    throw new IllegalStateException("unknown type:" + luggageServiceType.name());
                }
                v0Var = v0.WASERVICE;
            }
            v0Var2 = v0Var;
        }
        int i16 = 0;
        boolean booleanExtra = intent.getBooleanExtra("EXTRA_KEY_AGGRESSIVE", false);
        int iG = c2.g(intent, "EXTRA_KEY_PRELOAD_SCENE", -1);
        r5[] r5VarArrValues = r5.values();
        int length = r5VarArrValues.length;
        while (true) {
            if (i16 >= length) {
                r5Var = null;
                break;
            }
            r5 r5Var2 = r5VarArrValues[i16];
            if (iG == r5Var2.ordinal()) {
                r5Var = r5Var2;
                break;
            }
            i16++;
        }
        com.tencent.mm.plugin.appbrand.app.i0.f70786c = true;
        if (v0Var2 == v0Var3) {
            m2.j("MicroMsg.AppBrandProcessProfileInit[applaunch][PreloadProfile][preload]", "dl: AppBrandProcessPreloader said I can not preload [nil] type.", null);
        } else {
            AppBrandPreloadProfiler appBrandPreloadProfiler2 = appBrandPreloadProfiler == null ? new AppBrandPreloadProfiler() : appBrandPreloadProfiler;
            appBrandPreloadProfiler2.f83785h = SystemClock.elapsedRealtime();
            x3.h(new com.tencent.mm.plugin.appbrand.app.g0(new com.tencent.mm.plugin.appbrand.app.f0(v0Var2, booleanExtra, intExtra, appBrandPreloadProfiler2, r5Var)));
        }
        m2.j("MicroMsg.AppBrandTaskPreloadReceiver", "[PreloadProfile][%s] Trigger cost [%d]ms Receiver cost [%d]ms, at [%d], level [%d], scene[%s]", str, Long.valueOf(SystemClock.elapsedRealtime() - longExtra), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Long.valueOf(jElapsedRealtime), Integer.valueOf(intExtra), r5Var);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        a("", intent);
    }
}
