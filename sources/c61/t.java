package c61;

import ph5.c1;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f19798d;

    /* renamed from: e */
    public final /* synthetic */ int f19799e;

    /* renamed from: f */
    public final /* synthetic */ u f19800f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, u uVar) {
        super(1);
        this.f19798d = lVar;
        this.f19799e = i16;
        this.f19800f = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d61.z result = (d61.z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        result.toString();
        boolean z16 = result instanceof d61.y;
        u uVar = this.f19800f;
        int i16 = this.f19799e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f19798d;
        if (z16) {
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(uVar, 0, "ok", null));
        } else if (result instanceof d61.x) {
            d61.x xVar = (d61.x) result;
            String str = "fail:" + xVar.f208353b;
            int i17 = xVar.f208352a;
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(uVar, i17, str, c1.h(new oh5.l("errCode", Integer.valueOf(i17)))));
        }
        return oh5.f0.f319900a;
    }
}
