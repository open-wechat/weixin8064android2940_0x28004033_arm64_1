package com.tencent.mm.feature.performance;

/* loaded from: classes8.dex */
public class g2 implements rh.a {
    public g2(c2 c2Var) {
    }

    @Override // rh.a
    public void a(int i16) {
        if (!qy1.d.g().l("clicfg_matrix_trim_memory_appbrandsimpleimageloader_v2", true, false, true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance.AppBrandSimpleImageLoader.BackgroundTrim", "trim disabled", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance.AppBrandSimpleImageLoader.BackgroundTrim", "systemTrim: level %s", Integer.valueOf(i16));
        wt0.n nVar = (wt0.n) wt0.d0.f417016a.f416998e;
        synchronized (nVar.f417036a) {
            ((wt0.m) nVar.f417036a).clear();
        }
    }

    @Override // rh.a
    public void b() {
        int size;
        if (!qy1.d.g().l("clicfg_matrix_trim_memory_appbrandsimpleimageloader_v2", true, false, true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance.AppBrandSimpleImageLoader.BackgroundTrim", "trim disabled", null);
            return;
        }
        Object[] objArr = new Object[1];
        wt0.b bVar = wt0.d0.f417016a;
        wt0.n nVar = (wt0.n) bVar.f416998e;
        synchronized (nVar.f417036a) {
            size = ((com.tencent.mm.sdk.platformtools.u2) nVar.f417036a).size();
        }
        objArr[0] = Integer.valueOf(size);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance.AppBrandSimpleImageLoader.BackgroundTrim", "backgroundTrim: %s", objArr);
        wt0.n nVar2 = (wt0.n) bVar.f416998e;
        synchronized (nVar2.f417036a) {
            ((wt0.m) nVar2.f417036a).clear();
        }
    }
}
