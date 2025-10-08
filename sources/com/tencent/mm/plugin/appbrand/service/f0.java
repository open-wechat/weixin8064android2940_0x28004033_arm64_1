package com.tencent.mm.plugin.appbrand.service;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.ee;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f0 extends com.tencent.mm.plugin.appbrand.page.l2 {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c0 f83500i;

    public f0(c0 c0Var) {
        this.f83500i = c0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.l2
    public void x(AppBrandRuntime appBrandRuntime, JSONObject eventData) {
        if (appBrandRuntime == this.f83500i.I0()) {
            ee eeVar = (ee) this.f83500i.I0().T1.b();
            eeVar.getClass();
            kotlin.jvm.internal.o.g(eventData, "eventData");
            String strOptString = eventData.optString("sessionId");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeLaunchSessionPlugin", "didDispatchEnterForegroundEvent appId:" + eeVar.f73591a.f70470m + ", sessionId:" + strOptString, null);
            kotlin.jvm.internal.o.d(strOptString);
            eeVar.f73592b = strOptString;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.l2
    public void y(AppBrandRuntime appBrandRuntime, boolean z16, JSONObject jSONObject) throws JSONException {
        boolean z17;
        this.f83500i.P0(jSONObject);
        k6 k6VarI0 = this.f83500i.I0();
        ee eeVar = (ee) k6VarI0.T1.b();
        try {
            JSONObject jSONObjectI = k6VarI0.a0().i();
            if (jSONObjectI != null) {
                jSONObject.put("shareInfo", jSONObjectI);
            }
        } catch (JSONException unused) {
        }
        eeVar.getClass();
        String str = null;
        if ((ee.f73589d || ee.f73590e) && kotlin.jvm.internal.o.b(eeVar.f73591a.a0().f28806v, eeVar.f73592b)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeLaunchSessionPlugin", "shouldAppendRefererInfoToEnterForegroundEvent return false, appId:" + eeVar.f73591a.f70470m + ", sessionId:" + eeVar.f73592b, null);
            z17 = false;
        } else {
            z17 = true;
        }
        if (!z17) {
            jSONObject.remove("referrerInfo");
        }
        com.tencent.mm.plugin.appbrand.report.model.y yVarH = k6VarI0.d0().getReporter().h();
        try {
            if (z16) {
                com.tencent.mm.plugin.appbrand.report.model.j.c(k6VarI0, jSONObject);
                com.tencent.mm.plugin.appbrand.report.model.j.a(k6VarI0, jSONObject);
                try {
                    try {
                        jSONObject.put("isEntrance", yVarH.c(k6VarI0.X()));
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandPageVisitStatisticsHelper", e16, "fillEventOnAppEnterForeground", new Object[0]);
                    }
                    jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, eeVar.a());
                } finally {
                    try {
                        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, eeVar.a());
                    } catch (JSONException unused2) {
                    }
                }
            } else {
                try {
                    try {
                        com.tencent.mm.plugin.appbrand.report.model.j.b(k6VarI0, jSONObject);
                        com.tencent.mm.plugin.appbrand.report.model.j.a(k6VarI0, jSONObject);
                        com.tencent.mm.plugin.appbrand.report.model.w wVar = k6VarI0.d0().getReporter().h().peek().f83022d;
                        if (wVar != null) {
                            str = wVar.f83023a;
                        }
                        jSONObject.put("referpagepath", str);
                        jSONObject.put("clickTimestamp", k6VarI0.a0().I);
                        jSONObject.put("isEntrance", yVarH.c(k6VarI0.d0().getCurrentUrl()));
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandPageVisitStatisticsHelper", e17, "fillEventOnAppEnterForeground", new Object[0]);
                    }
                } catch (Throwable th6) {
                    try {
                        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, eeVar.a());
                    } catch (JSONException unused3) {
                    }
                    throw th6;
                }
            }
        } catch (JSONException unused4) {
        }
    }
}
