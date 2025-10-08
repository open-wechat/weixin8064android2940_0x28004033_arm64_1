package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class f8 implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ g8 f73624d;

    public f8(g8 g8Var) {
        this.f73624d = g8Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (r11.b.SUSPEND == bVar) {
            g8 g8Var = this.f73624d;
            g8Var.f73756b.f79154b2.f342748b.f342745a.clear();
            g11.e eVarA = g11.a0.a(g8Var.f73756b.f79168p2.f234989b);
            if (eVarA != null && eVarA.f235042w) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                eVarA.f235041v = jCurrentTimeMillis;
                eVarA.f235044y = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "resetAdHotStartBaseTime when onSuspend, reset time: %s", Long.valueOf(jCurrentTimeMillis));
            }
            com.tencent.mm.plugin.appbrand.report.quality.r0.c(str, 4);
        }
    }
}
