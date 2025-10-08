package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class u6 extends e3 {

    /* renamed from: b */
    public final /* synthetic */ k6 f84054b;

    public u6(k6 k6Var) {
        this.f84054b = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public String b() {
        return "WaitForMagicAdMiniProgramInstaller";
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void c() {
        k6 k6Var = this.f84054b;
        k6Var.M2 = new w91.p(k6Var.f70470m, new v6(this));
        ((dj.k0) ((dj.m) bv4.n0.c(dj.m.class))).getClass();
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_reward_ad_init_with_coroutine, -1) == 1) {
            w91.p pVar = this.f84054b.M2;
            di5.a aVar = new di5.a() { // from class: com.tencent.mm.plugin.appbrand.u6$$a
                @Override // di5.a
                public final Object invoke() {
                    k6 k6Var2 = this.f84055d.f84054b;
                    k6Var2.M2.b(k6Var2.U());
                    return null;
                }
            };
            pVar.getClass();
            kotlinx.coroutines.l.d(pVar.f389905g, null, null, new w91.o(pVar, aVar, null), 3, null);
            com.tencent.mm.sdk.platformtools.m2.j("MagicAdMiniProgramInstaller", "appId[" + pVar.f389899a + "], prepareV2() called", null);
        } else {
            this.f84054b.M2.a();
            k6 k6Var2 = this.f84054b;
            k6Var2.M2.b(k6Var2.U());
        }
        d();
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public boolean e() {
        return false;
    }
}
