package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class a5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandRuntime f70563d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandInitConfig f70564e;

    /* renamed from: f */
    public final /* synthetic */ j5 f70565f;

    public a5(j5 j5Var, AppBrandRuntime appBrandRuntime, AppBrandInitConfig appBrandInitConfig) {
        this.f70565f = j5Var;
        this.f70563d = appBrandRuntime;
        this.f70564e = appBrandInitConfig;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntime appBrandRuntime;
        this.f70565f.f74044i.c();
        if (this.f70563d == null) {
            this.f70565f.q();
        }
        j5 j5Var = this.f70565f;
        String str = this.f70564e.f72848d;
        Iterator it = j5Var.f74045m.iterator();
        while (true) {
            if (!it.hasNext()) {
                appBrandRuntime = (AppBrandRuntime) ((HashMap) j5Var.f74046n).get(str);
                break;
            } else {
                appBrandRuntime = (AppBrandRuntime) it.next();
                if (appBrandRuntime.f70470m.equals(str)) {
                    break;
                }
            }
        }
        if (appBrandRuntime != null) {
            this.f70565f.r(this.f70563d, appBrandRuntime, this.f70564e);
            return;
        }
        j5 j5Var2 = this.f70565f;
        AppBrandInitConfig cfg = this.f70564e;
        s8 s8Var = (s8) j5Var2;
        s8Var.getClass();
        kotlin.jvm.internal.o.g(cfg, "cfg");
        AppBrandRuntime rt5 = v1.a((AppBrandInitConfigWC) cfg, s8Var);
        if (rt5 == null) {
            try {
                Class cls = s8Var.f74042g;
                rt5 = (ge.n) ((AppBrandRuntime) new hn5.b(cls, cls).d(s8Var).f263458b);
            } catch (hn5.c unused) {
                rt5 = new k6((j5) s8Var);
            }
        }
        j5 j5Var3 = this.f70565f;
        AppBrandRuntime appBrandRuntime2 = this.f70563d;
        AppBrandInitConfig config = this.f70564e;
        s8 s8Var2 = (s8) j5Var3;
        s8Var2.getClass();
        ge.n nVar = (ge.n) appBrandRuntime2;
        kotlin.jvm.internal.o.g(rt5, "rt");
        kotlin.jvm.internal.o.g(config, "config");
        if (rt5.o0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWidgetImpl", "loadNew(), runtime[" + rt5.f70470m + "] initialized, should be persistent, use loadExisted() instead", null);
            s8Var2.r(nVar, rt5, config);
            if (kotlin.jvm.internal.o.b(rt5.f70464e, s8Var2)) {
                com.tencent.mm.plugin.appbrand.report.y2.f83335a.e((AppBrandInitConfigWC) config);
            }
            if (s8Var2.f74040e) {
                rt5.L();
                return;
            }
            return;
        }
        rt5.f70471n = nVar;
        rt5.n0(config);
        s8Var2.f74045m.push(rt5);
        s8Var2.a(rt5.f70478r);
        if (nVar != null) {
            nVar.I();
        }
        rt5.z0();
        if (kotlin.jvm.internal.o.b(rt5.f70464e, s8Var2)) {
            com.tencent.mm.plugin.appbrand.report.y2.f83335a.c((AppBrandInitConfigWC) config);
        }
    }
}
