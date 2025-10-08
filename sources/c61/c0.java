package c61;

import ph5.c1;

/* loaded from: classes8.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f19773d;

    /* renamed from: e */
    public final /* synthetic */ int f19774e;

    /* renamed from: f */
    public final /* synthetic */ d0 f19775f;

    /* renamed from: g */
    public final /* synthetic */ d61.w f19776g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, d0 d0Var, d61.w wVar) {
        super(1);
        this.f19773d = lVar;
        this.f19774e = i16;
        this.f19775f = d0Var;
        this.f19776g = wVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d61.z result = (d61.z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        result.toString();
        boolean z16 = result instanceof d61.y;
        int i16 = this.f19774e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f19773d;
        if (z16) {
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(this.f19775f, 0, "ok", null));
            ((d61.b) this.f19776g.f208351b).f208298b = null;
        } else if (result instanceof d61.x) {
            d61.x xVar = (d61.x) result;
            String str = "fail:" + xVar.f208353b;
            int i17 = xVar.f208352a;
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(this.f19775f, i17, str, c1.h(new oh5.l("errCode", Integer.valueOf(i17)))));
        }
        return oh5.f0.f319900a;
    }
}
