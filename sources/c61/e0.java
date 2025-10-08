package c61;

import ph5.c1;

/* loaded from: classes8.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f19784d;

    /* renamed from: e */
    public final /* synthetic */ int f19785e;

    /* renamed from: f */
    public final /* synthetic */ g0 f19786f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, g0 g0Var) {
        super(1);
        this.f19784d = lVar;
        this.f19785e = i16;
        this.f19786f = g0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d61.z result = (d61.z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        result.toString();
        boolean z16 = result instanceof d61.y;
        g0 g0Var = this.f19786f;
        int i16 = this.f19785e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f19784d;
        if (z16) {
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(g0Var, 0, "ok", null));
        } else if (result instanceof d61.x) {
            d61.x xVar = (d61.x) result;
            String str = "fail:" + xVar.f208353b;
            int i17 = xVar.f208352a;
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(g0Var, i17, str, c1.h(new oh5.l("errCode", Integer.valueOf(i17)))));
        }
        return oh5.f0.f319900a;
    }
}
