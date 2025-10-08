package com.tencent.mm.plugin.appbrand.app;

import com.tencent.mm.plugin.appbrand.task.AppBrandPreloadProfiler;

/* loaded from: classes8.dex */
public class f0 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.task.v0 f70739d;

    /* renamed from: e */
    public final /* synthetic */ boolean f70740e;

    /* renamed from: f */
    public final /* synthetic */ int f70741f;

    /* renamed from: g */
    public final /* synthetic */ AppBrandPreloadProfiler f70742g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.r5 f70743h;

    public f0(com.tencent.mm.plugin.appbrand.task.v0 v0Var, boolean z16, int i16, AppBrandPreloadProfiler appBrandPreloadProfiler, com.tencent.mm.plugin.appbrand.service.r5 r5Var) {
        this.f70739d = v0Var;
        this.f70740e = z16;
        this.f70741f = i16;
        this.f70742g = appBrandPreloadProfiler;
        this.f70743h = r5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Exception {
        i0.f70786c = true;
        boolean z16 = i0.f70785b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessProfileInit[applaunch][PreloadProfile][preload]", "start misc preload type[%s], aggressive[%b], reason[%s], skip[%b], level[%d]", this.f70739d, Boolean.valueOf(this.f70740e), (String) obj, Boolean.valueOf(z16), Integer.valueOf(this.f70741f));
        if (!z16) {
            try {
                com.tencent.mm.plugin.appbrand.ipc.f.a();
                if (this.f70740e) {
                    if (com.tencent.mm.plugin.appbrand.task.q.b(this.f70739d)) {
                        com.tencent.mm.plugin.appbrand.task.q.j(this.f70739d, null, true, this.f70742g, this.f70743h, this.f70741f);
                    }
                    i0.a("preload aggressive before keepalive");
                    if (com.tencent.mm.app.z.f51272c.equals(com.tencent.mm.plugin.appbrand.task.x0.f84002n)) {
                        com.tencent.mm.plugin.appbrand.keepalive.j.a(new f0$$a());
                    }
                } else {
                    com.tencent.mm.plugin.appbrand.task.q.j(this.f70739d, null, false, this.f70742g, this.f70743h, this.f70741f);
                }
            } catch (Exception e16) {
                if (com.tencent.mm.plugin.appbrand.k6.W2) {
                    throw e16;
                }
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandProcessProfileInit[applaunch][PreloadProfile][preload]", e16, "Preload [%s] in IdleHandler encountered Exception", this.f70739d.name());
            }
        }
        return 0;
    }
}
