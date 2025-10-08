package gu;

/* loaded from: classes12.dex */
public final class w3 extends com.tencent.mm.app.k2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginBrandEcs", "onAppBackground", null);
        f0 f0Var = f0.f255902a;
        if (f0.f255903b && ((Boolean) ((oh5.n) f0.f255908g).getValue()).booleanValue()) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            y yVar = y.f256080d;
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.w(yVar, 3000L, null);
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginBrandEcs", "onAppForeground", null);
        f0.f255902a.a("onAppForeground");
        r0.f256019a.d(h0.f255935e);
        g2 g2Var = (g2) ((iu.j) bv4.n0.c(iu.j.class));
        g2Var.getClass();
        r.f256012a.g(false);
        if (g2Var.sa()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - com.tencent.mm.plugin.biz.q.f88451d;
            if (jCurrentTimeMillis >= g2Var.f255930s) {
                ((rd5.t0) rd5.t0.f344539d).h(new w1(g2Var), "onAppForeground");
            } else {
                rd5.u0 u0Var = rd5.t0.f344539d;
                v1 v1Var = new v1(g2Var);
                long j16 = g2Var.f255930s - jCurrentTimeMillis;
                if (j16 < 5000) {
                    j16 = 5000;
                }
                ((rd5.t0) u0Var).k(v1Var, j16, "onAppForeground");
            }
        }
    }
}
