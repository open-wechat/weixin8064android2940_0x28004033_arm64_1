package c61;

import ph5.c1;

/* loaded from: classes8.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f19788d;

    /* renamed from: e */
    public final /* synthetic */ int f19789e;

    /* renamed from: f */
    public final /* synthetic */ h f19790f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, h hVar) {
        super(1);
        this.f19788d = lVar;
        this.f19789e = i16;
        this.f19790f = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d61.z result = (d61.z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        result.toString();
        boolean z16 = result instanceof d61.y;
        h hVar = this.f19790f;
        int i16 = this.f19789e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f19788d;
        if (z16) {
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(hVar, 0, "ok", c1.h(new oh5.l("connected", ((d61.y) result).f208354a))));
        } else if (result instanceof d61.x) {
            d61.x xVar = (d61.x) result;
            String str = "fail:" + xVar.f208353b;
            int i17 = xVar.f208352a;
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(hVar, i17, str, c1.h(new oh5.l("errCode", Integer.valueOf(i17)))));
        }
        return oh5.f0.f319900a;
    }
}
