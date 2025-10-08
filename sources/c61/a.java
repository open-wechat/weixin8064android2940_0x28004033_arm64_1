package c61;

import ph5.c1;

/* loaded from: classes8.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f19766d;

    /* renamed from: e */
    public final /* synthetic */ int f19767e;

    /* renamed from: f */
    public final /* synthetic */ b f19768f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, b bVar) {
        super(1);
        this.f19766d = lVar;
        this.f19767e = i16;
        this.f19768f = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d61.z result = (d61.z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        result.toString();
        boolean z16 = result instanceof d61.y;
        b bVar = this.f19768f;
        int i16 = this.f19767e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f19766d;
        if (z16) {
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(bVar, 0, "ok", null));
        } else if (result instanceof d61.x) {
            d61.x xVar = (d61.x) result;
            String str = "fail:" + xVar.f208353b;
            int i17 = xVar.f208352a;
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(bVar, i17, str, c1.h(new oh5.l("errCode", Integer.valueOf(i17)))));
        }
        return oh5.f0.f319900a;
    }
}
