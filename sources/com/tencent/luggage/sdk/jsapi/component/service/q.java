package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.plugin.appbrand.utils.b3;
import com.tencent.mm.sdk.platformtools.m2;
import fk.r3;

/* loaded from: classes8.dex */
public class q implements b3 {

    /* renamed from: a */
    public final /* synthetic */ long f29020a;

    /* renamed from: b */
    public final /* synthetic */ boolean f29021b;

    /* renamed from: c */
    public final /* synthetic */ n f29022c;

    public q(n nVar, long j16, boolean z16) {
        this.f29022c = nVar;
        this.f29020a = j16;
        this.f29021b = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        m2.e("Luggage.AppBrandMiniProgramServiceLogicImp", "Inject EnvBootstrapScript Script Failed", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        m2.j("Luggage.AppBrandMiniProgramServiceLogicImp", "Inject EnvBootstrapScript Script Success", null);
        x xVar = (x) this.f29022c.F();
        if (xVar == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f29020a;
        boolean z16 = this.f29021b;
        r3.c(3, jCurrentTimeMillis, z16 ? 1 : 0, xVar.getAppId(), -1, 0, xVar.z().i());
    }
}
