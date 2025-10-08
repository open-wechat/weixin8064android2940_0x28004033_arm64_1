package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.launching.a1;
import com.tencent.mm.plugin.appbrand.launching.dd;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class f implements a1 {

    /* renamed from: a */
    public final /* synthetic */ long f80108a;

    /* renamed from: b */
    public final /* synthetic */ e f80109b;

    public f(e eVar, long j16) {
        this.f80109b = eVar;
        this.f80108a = j16;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.a1
    public boolean a(String[] strArr) {
        s0 s0VarB = s0.B();
        e eVar = this.f80109b;
        com.tencent.luggage.sdk.processes.s sVarD = s0VarB.d(eVar.f80086e);
        if (sVarD == null) {
            strArr[0] = eVar.f80086e;
            return true;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            nh5.a.a(2, sVarD.f29201b);
        }
        strArr[0] = com.tencent.mm.plugin.appbrand.report.quality.s.f(eVar.f80085d, sVarD.f29200a, true);
        s0.B().s(sVarD.f29200a, sVarD.f29201b);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.p0
    /* renamed from: c */
    public void b(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject, int i16) {
        Object[] objArr = new Object[5];
        objArr[0] = Boolean.valueOf(appBrandInitConfigWC != null);
        e eVar = this.f80109b;
        LaunchParcel launchParcel = eVar.f80085d;
        objArr[1] = launchParcel.f80015d;
        objArr[2] = launchParcel.f80016e;
        objArr[3] = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        objArr[4] = Long.valueOf(SystemClock.elapsedRealtime() - this.f80108a);
        m2.j("MicroMsg.AppBrand.Precondition.AbstractLaunchPreconditionProcess", "AppBrandPreLaunchProcessWC.onResult, config?:%b, username:%s, appId:%s, result:%d, cost:%d", objArr);
        a aVar = eVar.f80087f;
        if (aVar.g()) {
            return;
        }
        LaunchParcel launchParcel2 = eVar.f80085d;
        if (appBrandInitConfigWC == null) {
            String str = launchParcel2.f80016e;
            String str2 = launchParcel2.f80020i;
            AppBrandStatObject appBrandStatObject2 = launchParcel2.f80024o;
            if (appBrandStatObject2 != null && !x8.K0(appBrandStatObject2.f82717m)) {
                com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.k0.b(4, str, str2, appBrandStatObject2.f82717m, 0L);
            }
            aVar.e(null, null);
            return;
        }
        launchParcel2.b(appBrandInitConfigWC);
        dd.b(appBrandInitConfigWC, launchParcel2);
        appBrandInitConfigWC.S = launchParcel2.f80035u;
        appBrandInitConfigWC.V = launchParcel2.f80037w;
        appBrandInitConfigWC.f72867f2 = launchParcel2.G;
        appBrandInitConfigWC.f72875n2 = launchParcel2.N;
        LaunchParamsOptional launchParamsOptional = launchParcel2.f80028q;
        appBrandInitConfigWC.F1 = launchParamsOptional != null ? launchParamsOptional.f66313h : 0;
        appBrandInitConfigWC.H = launchParamsOptional == null ? "" : launchParamsOptional.f66315m;
        g gVar = new g(this, appBrandInitConfigWC);
        if (i9.GlobalAppbrand.l(aVar.f(), new h(this))) {
            final i iVar = new i(this, appBrandInitConfigWC, gVar);
            if (p.f80146a.a(appBrandInitConfigWC.f72848d, appBrandInitConfigWC.D1.c(), appBrandInitConfigWC.U1)) {
                aVar.j(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.f$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        f fVar = this.f80110d;
                        AppBrandProcessProxyUI.M6(fVar.f80109b.f80087f.getBaseContext(), null, new j(fVar, iVar));
                    }
                }, true);
                return;
            }
            AppBrandStatObject appBrandStatObject3 = launchParcel2.f80024o;
            if (!com.tencent.mm.plugin.appbrand.launching.teenmode.m.a(appBrandInitConfigWC, Integer.valueOf(appBrandStatObject3 != null ? appBrandStatObject3.f82713f : -1), launchParcel2.f80015d, launchParcel2.f80018g)) {
                String appId = appBrandInitConfigWC.f72848d;
                kotlin.jvm.internal.o.g(appId, "appId");
                if (!((l44.a0) n0.c(l44.a0.class)).Id(1, "weapp_".concat(appId))) {
                    aVar.j(new m(this, appBrandInitConfigWC, iVar), true);
                    return;
                }
            }
            iVar.run();
        }
    }
}
