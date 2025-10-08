package i91;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.b17;
import wq4.kv3;
import wq4.lv3;

/* loaded from: classes8.dex */
public final class e extends com.tencent.mm.plugin.appbrand.networking.d {

    /* renamed from: o, reason: collision with root package name */
    public final kv3 f268552o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f268553p;

    /* renamed from: q, reason: collision with root package name */
    public final o f268554q;

    public e(kv3 req, boolean z16) {
        kotlin.jvm.internal.o.g(req, "req");
        this.f268552o = req;
        this.f268553p = z16;
        l lVar = new l();
        lVar.f66577d = 1122;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaattr/launchwxaapp";
        lVar.f66574a = req;
        lVar.f66575b = new lv3();
        o oVarA = lVar.a();
        this.f268554q = oVarA;
        k(oVarA);
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String A() {
        String str = this.f268552o.f403490p;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String B() {
        String str = this.f268552o.f403491q;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public void v(int i16, int i17, String str, lv3 resp, n1 n1Var) {
        kotlin.jvm.internal.o.g(resp, "resp");
        super.v(i16, i17, str, resp, n1Var);
        m2.j("MicroMsg.AppBrand.CgiLaunchWxaAppForPreFetch", "onCgiBack response:" + ht0.a.b(resp), null);
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d, com.tencent.mm.modelbase.i
    public ma5.g j() {
        e91.c cVar = new e91.c();
        o oVar = this.f268554q;
        com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LaunchWxaAppRequest");
        ma5.g gVarA = cVar.a((kv3) fVar, this.f268553p, this);
        com.tencent.mm.protobuf.f fVar2 = oVar.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LaunchWxaAppRequest");
        e91.d.L((kv3) fVar2);
        com.tencent.mm.protobuf.f fVar3 = oVar.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LaunchWxaAppRequest");
        e91.d.K((kv3) fVar3);
        StringBuilder sb6 = new StringBuilder("run() with request ");
        com.tencent.mm.protobuf.f fVar4 = oVar.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar4, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LaunchWxaAppRequest");
        kv3 kv3Var = (kv3) fVar4;
        StringBuilder sb7 = new StringBuilder("LaunchWxaAppRequest{");
        StringBuilder sb8 = new StringBuilder("username[");
        sb8.append(kv3Var.f403491q);
        sb8.append("], appId[");
        sb8.append(kv3Var.f403481d);
        sb8.append("], sync[");
        sb8.append(kv3Var.f403483f == 1);
        sb8.append("], instanceId[");
        sb8.append(kv3Var.f403490p);
        sb8.append("], libVersion[");
        b17 b17Var = kv3Var.f403485h;
        sb8.append(b17Var != null ? b17Var.f395251d : 0);
        sb8.append("], ");
        sb8.append(ht0.a.a(kv3Var.f403497w));
        sb7.append(sb8.toString());
        sb6.append(sb7.toString());
        m2.j("MicroMsg.AppBrand.CgiLaunchWxaAppForPreFetch", sb6.toString(), null);
        return gVarA == null ? super.j() : gVarA;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public ma5.g r() {
        kv3 kv3Var = this.f268552o;
        if (com.tencent.mm.plugin.appbrand.networking.a.a(kv3Var.f403481d, kv3Var.f403491q)) {
            return null;
        }
        return ma5.h.b(new d(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String w() {
        String str = this.f268552o.f403481d;
        return str == null ? "" : str;
    }
}
