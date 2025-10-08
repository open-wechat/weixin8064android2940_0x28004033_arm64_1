package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class n6 extends e3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k6 f81067b;

    public n6(k6 k6Var) {
        this.f81067b = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public String b() {
        return "warmUpBackgroundFetchDataStorage";
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void c() {
        d();
        com.tencent.mm.plugin.appbrand.backgroundfetch.s1 s1Var = (com.tencent.mm.plugin.appbrand.backgroundfetch.s1) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundfetch.s1.class);
        if (s1Var instanceof com.tencent.mm.plugin.appbrand.backgroundfetch.l) {
            String str = this.f81067b.a0().f28810x;
            com.tencent.mm.plugin.appbrand.backgroundfetch.l lVar = (com.tencent.mm.plugin.appbrand.backgroundfetch.l) s1Var;
            lVar.aa(str, 1);
            lVar.aa(str, 0);
        }
    }
}
