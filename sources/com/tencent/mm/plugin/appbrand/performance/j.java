package com.tencent.mm.plugin.appbrand.performance;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class j extends f {
    public j(k6 k6Var) {
        super(k6Var);
        this.f82250m = k6Var.L1();
    }

    @Override // com.tencent.mm.plugin.appbrand.performance.f
    public void a() {
        if (this.f82250m) {
            try {
                m.a(this.f82245e, "Game", "DRAW_CALLS", ((b31.p) ((com.tencent.mm.plugin.appbrand.service.c0) com.tencent.mm.plugin.appbrand.l.b(this.f82245e).f70473p)).R0().f30024h.b());
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandPerformanceManagerWC", e16, "get QualityEvent of WAGame but fail.", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.performance.f
    public void b() throws hd.r {
        fg.a aVar;
        int i16;
        int i17;
        hd.p pVar;
        if (this.f82250m) {
            try {
                pVar = (hd.p) ((com.tencent.mm.plugin.appbrand.service.c0) com.tencent.mm.plugin.appbrand.l.b(this.f82245e).f70473p).H0(hd.p.class);
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandPerformanceManagerWC", e16, "get QualityEvent of WAGame but fail.", new Object[0]);
                aVar = null;
            }
            if (pVar == null) {
                throw new hd.r();
            }
            fg.h hVar = ((hd.a) pVar).y().f30024h;
            synchronized (hVar.f228814a) {
                aVar = hVar.f228816c;
            }
            if (aVar == null) {
                return;
            }
            h.e(this.f82244d, 303, Math.round(aVar.f228768a) + " fps");
            m.a(this.f82245e, "Game", "FPS_GAME_RT", (double) aVar.f228768a);
            m.a(this.f82245e, "Game", "FPS_GAME_EX", (double) aVar.f228769b);
            m.a(this.f82245e, "Game", "JANK", (double) aVar.f228770c);
            m.a(this.f82245e, "Game", "BIG_JANK", aVar.f228771d);
            m.a(this.f82245e, "Game", "STUTTER", aVar.f228772e);
            try {
                b31.p pVar2 = (b31.p) ((com.tencent.mm.plugin.appbrand.service.c0) com.tencent.mm.plugin.appbrand.l.b(this.f82245e).f70473p);
                fg.h hVar2 = pVar2.R0().f30024h;
                synchronized (hVar2.f228814a) {
                    i16 = hVar2.f228828o.f228798a;
                }
                m.a(this.f82245e, "Game", "FPS_GAME_LAG", i16);
                fg.h hVar3 = pVar2.R0().f30024h;
                synchronized (hVar3.f228814a) {
                    i17 = hVar3.f228828o.f228799b;
                }
                m.a(this.f82245e, "Game", "FPS_GAME_LOW", i17);
            } catch (Exception e17) {
                m2.n("MicroMsg.AppBrandPerformanceManagerWC", e17, "get QualityEvent of WAGame but fail.", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.performance.f
    public void c() {
        if (this.f82250m) {
            try {
                m.a(this.f82245e, "Game", "TRIANGLES", ((b31.p) ((com.tencent.mm.plugin.appbrand.service.c0) com.tencent.mm.plugin.appbrand.l.b(this.f82245e).f70473p)).R0().f30024h.d());
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandPerformanceManagerWC", e16, "get QualityEvent of WAGame but fail.", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.performance.f
    public void d() {
        if (this.f82250m) {
            try {
                m.a(this.f82245e, "Game", "VERTEXES", ((b31.p) ((com.tencent.mm.plugin.appbrand.service.c0) com.tencent.mm.plugin.appbrand.l.b(this.f82245e).f70473p)).R0().f30024h.e());
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandPerformanceManagerWC", e16, "get QualityEvent of WAGame but fail.", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.performance.f
    public void e() {
        if (this.f82250m && !this.f82244d.q0()) {
            QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f82245e, true);
            int iA0 = qualitySessionRuntimeB != null ? x8.a0(a3.f181960a) - qualitySessionRuntimeB.f83060x : Integer.MAX_VALUE;
            if (iA0 != Integer.MAX_VALUE) {
                h.e(this.f82244d, 103, iA0 + "m");
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.performance.f
    public void f() {
        super.f();
        if (this.f82250m) {
            fd.a0 a0VarH = fd.b0.INST.h();
            m.a(this.f82245e, "Hardware", "NATIVE_MEMORY", a0VarH.f227806b);
            h.e(this.f82244d, 105, a0VarH.f227815k);
            m.a(this.f82245e, "Hardware", "SYSTEM_MEMORY", a0VarH.f227809e);
            m.a(this.f82245e, "Hardware", "TOTAL_SWAP_MEMORY", a0VarH.f227810f);
            m.a(this.f82245e, "Hardware", "JAVA_HEAP_MEMORY", a0VarH.f227811g);
            m.a(this.f82245e, "Hardware", "PRIVATE_OTHER_MEMORY", a0VarH.f227812h);
            m.a(this.f82245e, "Hardware", "CODE_MEMORY", a0VarH.f227813i);
            m.a(this.f82245e, "Hardware", "STACK_MEMORY", a0VarH.f227814j);
            m.a(this.f82245e, "Hardware", "GRAPHICS_MEMORY", a0VarH.f227808d);
            m.a(this.f82245e, "Hardware", "DALVIK_MEMORY", a0VarH.f227807c);
        }
    }
}
