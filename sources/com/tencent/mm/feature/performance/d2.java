package com.tencent.mm.feature.performance;

import com.tencent.matrix.mallctl.MallCtl;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class d2 implements rh.a {

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f63601d = false;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f63602e = false;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f63603f = false;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f63604g = false;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f63605h = false;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f63606i = false;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c2 f63607m;

    public d2(c2 c2Var) {
        this.f63607m = c2Var;
    }

    @Override // rh.a
    public void a(int i16) {
        if (vs4.c.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "debugger env: flush", null);
            c();
            d();
        }
    }

    @Override // rh.a
    public void b() {
        c();
        d();
    }

    public final void c() {
        this.f63601d = pg.a.h(iw1.d0.clicfg_matrix_trim_memory_madvise_mmkv, true, false);
        iw1.d0 d0Var = iw1.d0.clicfg_matrix_trim_memory_madvise_x_so;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.f63602e = pg.a.h(d0Var, vs4.c.a(), false);
        this.f63603f = pg.a.h(iw1.d0.clicfg_matrix_trim_memory_madvise_x_odex, false, false);
        this.f63604g = pg.a.h(iw1.d0.clicfg_matrix_trim_memory_madvise_x_base_apk, false, false);
        this.f63605h = pg.a.h(iw1.d0.clicfg_matrix_trim_memory_madvise_x_tinker_apk, false, false);
        this.f63606i = pg.a.h(iw1.d0.clicfg_matrix_trim_memory_madvise_x_mm_apk, false, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "MADV_DONTNEED: mmkv=%s, xso=%s, xodex=%s, baseApk=%s, tinkerApk=%s, mmApk=%s", Boolean.valueOf(this.f63601d), Boolean.valueOf(this.f63602e), Boolean.valueOf(this.f63603f), Boolean.valueOf(this.f63604g), Boolean.valueOf(this.f63605h), Boolean.valueOf(this.f63606i));
    }

    public final void d() {
        iw1.d0 d0Var = iw1.d0.clicfg_matrix_trim_memory_madvise_enable;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!pg.a.g(d0Var, vs4.c.a())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "MADV_DONTNEED: madvise disabled by expt", null);
            return;
        }
        if (!eo.q.b("xperf")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PluginPerformance", "MADV_DONTNEED: ExpansionsProxy: xperf NOT installed", null);
        } else if (System.currentTimeMillis() - this.f63607m.f63592f < TimeUnit.MINUTES.toMillis(1L)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PluginPerformance", "MADV_DONTNEED: avoid trimming frequently", null);
        } else {
            ((rd5.t0) rd5.t0.f344539d).q(new Runnable() { // from class: com.tencent.mm.feature.performance.d2$$a
                @Override // java.lang.Runnable
                public final void run() {
                    d2 d2Var = this.f63608d;
                    d2Var.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "MADV_DONTNEED: do trim", null);
                        MallCtl.a(new e2(d2Var));
                    } catch (Throwable th6) {
                        try {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PluginPerformance", th6, "", new Object[0]);
                            d2Var.f63607m.f63592f = System.currentTimeMillis();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "MADV_DONTNEED: trim done. cost [%s]. error[%s]", Long.valueOf(d2Var.f63607m.f63592f - jCurrentTimeMillis), Boolean.TRUE);
                        } finally {
                            d2Var.f63607m.f63592f = System.currentTimeMillis();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "MADV_DONTNEED: trim done. cost [%s]. error[%s]", Long.valueOf(d2Var.f63607m.f63592f - jCurrentTimeMillis), Boolean.FALSE);
                        }
                    }
                }
            }, "trim-madvise");
        }
    }
}
