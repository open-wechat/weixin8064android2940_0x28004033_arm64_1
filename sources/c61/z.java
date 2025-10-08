package c61;

import ph5.c1;

/* loaded from: classes8.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f19807d;

    /* renamed from: e */
    public final /* synthetic */ int f19808e;

    /* renamed from: f */
    public final /* synthetic */ b0 f19809f;

    /* renamed from: g */
    public final /* synthetic */ d61.w f19810g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, b0 b0Var, d61.w wVar) {
        super(1);
        this.f19807d = lVar;
        this.f19808e = i16;
        this.f19809f = b0Var;
        this.f19810g = wVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d61.z result = (d61.z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        result.toString();
        boolean z16 = result instanceof d61.y;
        b0 b0Var = this.f19809f;
        int i16 = this.f19808e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f19807d;
        if (z16) {
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(b0Var, 0, "ok", null));
            ((d61.b) this.f19810g.f208351b).f208298b = new y(lVar, b0Var);
        } else if (result instanceof d61.x) {
            d61.x xVar = (d61.x) result;
            String str = "fail:" + xVar.f208353b;
            int i17 = xVar.f208352a;
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(b0Var, i17, str, c1.h(new oh5.l("errCode", Integer.valueOf(i17)))));
        }
        return oh5.f0.f319900a;
    }
}
