package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.Log;
import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.x2;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.plugin.appbrand.task.y0;
import com.tencent.mm.plugin.appbrand.y5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;
import s65.a1;

/* loaded from: classes8.dex */
public abstract class l0 {
    public static void a(Context context, ActivityStarterIpcDelegate activityStarterIpcDelegate, final AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject stat) {
        JSONObject jSONObject;
        m2.j("MicroMsg.AppBrand.PreconditionUtil", "startAppOnInitConfigGot, %s", appBrandInitConfigWC);
        com.tencent.mm.plugin.appbrand.launching.g0.a(appBrandInitConfigWC, stat);
        boolean z16 = x8.f182599a;
        appBrandInitConfigWC.V1 = System.currentTimeMillis();
        kotlin.jvm.internal.o.g(stat, "stat");
        if (com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.h.a(appBrandInitConfigWC, stat)) {
            s0 s0VarA = s0.f83978h.a();
            String str = appBrandInitConfigWC.f28808w;
            kotlin.jvm.internal.o.f(str, "getWxaLaunchInstanceId(...)");
            String appId = appBrandInitConfigWC.f72848d;
            kotlin.jvm.internal.o.f(appId, "appId");
            s0VarA.b(str, appId);
            if (!TextUtils.isEmpty(appBrandInitConfigWC.S)) {
                try {
                    jSONObject = new JSONObject(!TextUtils.isEmpty(appBrandInitConfigWC.S) ? appBrandInitConfigWC.S : appBrandInitConfigWC.D.f72904q);
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                }
                String strOptString = jSONObject.optString("instanceId", "");
                if (!(strOptString == null || strOptString.length() == 0)) {
                    appBrandInitConfigWC.g(strOptString);
                    appBrandInitConfigWC.f72862a2 = new QualitySession(appBrandInitConfigWC.f28808w, appBrandInitConfigWC, stat, com.tencent.mm.plugin.appbrand.report.quality.s.d());
                }
                String strOptString2 = jSONObject.optString("sessionId", "");
                if (!(strOptString2 == null || strOptString2.length() == 0)) {
                    m2.j("Luggage.AppBrandInitConfigLU", "resetSession(%s) %s", strOptString2, Log.getStackTraceString(new Throwable()));
                    appBrandInitConfigWC.f28806v = strOptString2;
                }
            }
            Context contextA = mt4.a.a(context);
            if (contextA == null) {
                contextA = a3.f181960a;
            }
            a1.f(new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.g(contextA, appBrandInitConfigWC, stat));
            z = true;
        }
        if (z) {
            if (context instanceof Activity) {
                appBrandInitConfigWC.R1 = stat;
                com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.u.a((Activity) context, appBrandInitConfigWC, stat);
            }
            m2.j("MicroMsg.AppBrand.AppLaunchLogic", "startAppImpl [applaunch] start functional runtime, config[%s]", appBrandInitConfigWC);
            return;
        }
        zc1.e0 e0Var = new zc1.e0();
        try {
            com.tencent.luggage.sdk.processes.x xVarX = s0.B().x(context, new y0(appBrandInitConfigWC, stat, activityStarterIpcDelegate), e0Var, new di5.l() { // from class: com.tencent.mm.plugin.appbrand.launching.w2$$a
                @Override // di5.l
                public final Object invoke(Object obj) {
                    String processName = (String) obj;
                    String appId2 = appBrandInitConfigWC.f72848d;
                    kotlin.jvm.internal.o.g(processName, "processName");
                    kotlin.jvm.internal.o.g(appId2, "appId");
                    com.tencent.mm.ipcinvoker.d0.d(processName, IPCVoid.f64407d, com.tencent.mm.plugin.appbrand.app.b0.class, new com.tencent.mm.plugin.appbrand.app.d0(appId2, processName));
                    return null;
                }
            });
            m2.j("MicroMsg.AppBrand.AppLaunchLogic", "[applaunch] startAppOnInitConfigGot %s", appBrandInitConfigWC);
            if (xVarX == com.tencent.luggage.sdk.processes.x.f29215d && x2.j(appBrandInitConfigWC.f28808w) == null) {
                m2.j("MicroMsg.AppBrand.AppLaunchLogic", "[applaunch] init AppLaunchPrepareProcess boost instance, appId:%s, versionType:%d, instanceId:%s", appBrandInitConfigWC.f72848d, Integer.valueOf(appBrandInitConfigWC.f72851g), appBrandInitConfigWC.f28808w);
                new x2(((com.tencent.mm.plugin.appbrand.task.j) e0Var.f443487a).i(), appBrandInitConfigWC, stat).m();
                y5.b(21, appBrandInitConfigWC.f72848d, appBrandInitConfigWC.L, appBrandInitConfigWC.f72851g, appBrandInitConfigWC.f28816z);
            }
        } catch (AndroidRuntimeException e16) {
            m2.e("MicroMsg.AppBrand.AppLaunchLogic", "startAppImpl re = %s", e16);
        }
    }
}
