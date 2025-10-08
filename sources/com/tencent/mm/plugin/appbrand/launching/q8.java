package com.tencent.mm.plugin.appbrand.launching;

import android.util.Log;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public abstract class q8 implements n1, c65.a {

    /* renamed from: d, reason: collision with root package name */
    public AppBrandRuntime f80208d;

    /* renamed from: e, reason: collision with root package name */
    public volatile n1 f80209e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f80210f;

    public q8(AppBrandRuntime runtime, n1 referenced) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(referenced, "referenced");
        this.f80208d = runtime;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchPrepareCallbackWrapper", "<init> hash=" + hashCode(), null);
        runtime.keep(this);
        this.f80209e = referenced;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void A() {
        try {
            n1 n1Var = this.f80209e;
            if (n1Var != null) {
                n1Var.A();
            }
        } catch (Throwable th6) {
            if (!this.f80210f) {
                throw th6;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LaunchPrepareCallbackWrapper", "tryOfThrows when dead, get exception: " + Log.getStackTraceString(th6), null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void d() {
        try {
            n1 n1Var = this.f80209e;
            if (n1Var != null) {
                n1Var.d();
            }
        } catch (Throwable th6) {
            if (!this.f80210f) {
                throw th6;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LaunchPrepareCallbackWrapper", "tryOfThrows when dead, get exception: " + Log.getStackTraceString(th6), null);
        }
    }

    public abstract void dead();

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void e(long j16) {
        try {
            n1 n1Var = this.f80209e;
            if (n1Var != null) {
                n1Var.e(j16);
            }
        } catch (Throwable th6) {
            if (!this.f80210f) {
                throw th6;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LaunchPrepareCallbackWrapper", "tryOfThrows when dead, get exception: " + Log.getStackTraceString(th6), null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void g(String migrateTargetAppId) {
        kotlin.jvm.internal.o.g(migrateTargetAppId, "migrateTargetAppId");
        try {
            n1 n1Var = this.f80209e;
            if (n1Var != null) {
                n1Var.g(migrateTargetAppId);
            }
        } catch (Throwable th6) {
            if (!this.f80210f) {
                throw th6;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LaunchPrepareCallbackWrapper", "tryOfThrows when dead, get exception: " + Log.getStackTraceString(th6), null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void p() {
        try {
            n1 n1Var = this.f80209e;
            if (n1Var != null) {
                n1Var.p();
            }
        } catch (Throwable th6) {
            if (!this.f80210f) {
                throw th6;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LaunchPrepareCallbackWrapper", "tryOfThrows when dead, get exception: " + Log.getStackTraceString(th6), null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void q() {
        try {
            n1 n1Var = this.f80209e;
            if (n1Var != null) {
                n1Var.q();
            }
        } catch (Throwable th6) {
            if (!this.f80210f) {
                throw th6;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LaunchPrepareCallbackWrapper", "tryOfThrows when dead, get exception: " + Log.getStackTraceString(th6), null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.y4
    public void r(int i16) {
        try {
            n1 n1Var = this.f80209e;
            if (n1Var != null) {
                n1Var.r(i16);
            }
        } catch (Throwable th6) {
            if (!this.f80210f) {
                throw th6;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LaunchPrepareCallbackWrapper", "tryOfThrows when dead, get exception: " + Log.getStackTraceString(th6), null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void v() {
        try {
            n1 n1Var = this.f80209e;
            if (n1Var != null) {
                n1Var.v();
            }
        } catch (Throwable th6) {
            if (!this.f80210f) {
                throw th6;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LaunchPrepareCallbackWrapper", "tryOfThrows when dead, get exception: " + Log.getStackTraceString(th6), null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void w(AppBrandSysConfigLU appBrandSysConfigLU, AppBrandLaunchErrorAction appBrandLaunchErrorAction, AppStartupPerformanceReportBundle appStartupPerformanceReportBundle) {
        try {
            n1 n1Var = this.f80209e;
            if (n1Var != null) {
                n1Var.w(appBrandSysConfigLU, appBrandLaunchErrorAction, appStartupPerformanceReportBundle);
            }
        } catch (Throwable th6) {
            if (!this.f80210f) {
                throw th6;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LaunchPrepareCallbackWrapper", "tryOfThrows when dead, get exception: " + Log.getStackTraceString(th6), null);
        }
        if (this.f80210f) {
            return;
        }
        dead();
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void x(int i16) {
        try {
            n1 n1Var = this.f80209e;
            if (n1Var != null) {
                n1Var.x(i16);
            }
        } catch (Throwable th6) {
            if (!this.f80210f) {
                throw th6;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LaunchPrepareCallbackWrapper", "tryOfThrows when dead, get exception: " + Log.getStackTraceString(th6), null);
        }
    }
}
