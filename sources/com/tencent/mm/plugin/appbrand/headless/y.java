package com.tencent.mm.plugin.appbrand.headless;

import android.util.SparseIntArray;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.z0;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.m2;
import j11.v0;
import kotlin.jvm.internal.c0;

/* loaded from: classes8.dex */
public final class y implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandInitConfigWC f73888d;

    /* renamed from: e, reason: collision with root package name */
    public final AppBrandStatObject f73889e;

    /* renamed from: f, reason: collision with root package name */
    public final int f73890f;

    /* renamed from: g, reason: collision with root package name */
    public final v0 f73891g;

    /* renamed from: h, reason: collision with root package name */
    public final q f73892h;

    public y(BindRemoteServiceData data, v0 v0Var) {
        kotlin.jvm.internal.o.g(data, "data");
        z0 z0Var = new z0();
        AppBrandInitConfigWC config = data.f73847d;
        kotlin.jvm.internal.o.g(config, "config");
        AppBrandStatObject stat = data.f73848e;
        kotlin.jvm.internal.o.g(stat, "stat");
        this.f73888d = config;
        this.f73889e = stat;
        this.f73890f = data.f73849f;
        this.f73891g = v0Var;
        this.f73892h = z0Var;
    }

    public static final void a(k6 k6Var, y yVar, di5.a aVar) {
        String str = yVar.f73888d.f28813y;
        k6Var.Q.a(str == null || str.length() == 0 ? ModulePkgInfo.MAIN_MODULE_NAME : yVar.f73888d.f28813y, new s(yVar, k6Var, aVar), null, true);
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "AppBrandHeadlessStartService.RemoteLoader-" + this.f73890f;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.AppBrandHeadlessStartService.RemoteLoader", "run()-start, id:" + this.f73890f + ", appId:" + this.f73888d.f72848d + ", instanceId:" + this.f73888d.f28808w + ", sessionId:" + this.f73888d.f28806v, null);
        AppBrandInitConfigWC appBrandInitConfigWC = this.f73888d;
        appBrandInitConfigWC.R1 = this.f73889e;
        k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(appBrandInitConfigWC.f72848d);
        if (k6VarB != null && !k6VarB.R && !k6VarB.q0()) {
            a(k6VarB, this, r.f73875d);
            return;
        }
        c0 c0Var = new c0();
        k6 k6Var = new k6(new ob1.a());
        AppBrandInitConfigWC appBrandInitConfigWC2 = this.f73888d;
        SparseIntArray sparseIntArray = AppBrandRuntimeContainerWC.B;
        k6Var.n0(appBrandInitConfigWC2);
        k6Var.z0();
        k6Var.e1(new v(k6Var, c0Var, this));
        x xVar = new x(c0Var, this);
        String str = k6Var.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        je.k kVar = new je.k(str);
        xVar.invoke(kVar);
        k6Var.M.a(kVar);
    }
}
