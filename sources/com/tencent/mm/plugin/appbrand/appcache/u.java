package com.tencent.mm.plugin.appbrand.appcache;

import wq4.u20;
import wq4.xi3;
import wq4.yi3;

/* loaded from: classes8.dex */
public class u extends com.tencent.mm.plugin.appbrand.networking.d {

    /* renamed from: q */
    public static final w f71572q = new u$$a();

    /* renamed from: o */
    public final com.tencent.mm.modelbase.o f71573o;

    /* renamed from: p */
    public final xi3 f71574p;

    public u(xi3 xi3Var) {
        this.f71574p = xi3Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.finder.y0.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/getwxacdndownloadurl";
        lVar.f66574a = xi3Var;
        lVar.f66575b = new yi3();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f71573o = oVarA;
        k(oVarA);
    }

    public xi3 D() {
        return (xi3) this.f71573o.f66620a.f66594a;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d, com.tencent.mm.modelbase.i
    public synchronized ma5.g j() {
        long jCurrentTimeMillis;
        ma5.g gVarA;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        jCurrentTimeMillis = System.currentTimeMillis();
        gVarA = ((u$$a) f71572q).a(this);
        if (gVarA == null) {
            gVarA = super.j();
        }
        return gVarA.s(new v(this, jCurrentTimeMillis));
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String w() {
        String str = this.f71574p.f414342e;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public u20 z() {
        return this.f71574p.f414356v;
    }
}
