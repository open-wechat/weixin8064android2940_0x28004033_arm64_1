package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashMap;

/* loaded from: classes4.dex */
public final class s5 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f78007d;

    /* renamed from: e */
    public final /* synthetic */ int f78008e;

    /* renamed from: f */
    public final /* synthetic */ t5 f78009f;

    public s5(com.tencent.mm.plugin.appbrand.t8 t8Var, int i16, t5 t5Var) {
        this.f78007d = t8Var;
        this.f78008e = i16;
        this.f78009f = t5Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        JsApiGamelifeManager$GetGameLifeRedCountData jsApiGamelifeManager$GetGameLifeRedCountData = (JsApiGamelifeManager$GetGameLifeRedCountData) obj;
        boolean z16 = jsApiGamelifeManager$GetGameLifeRedCountData.f74103f;
        int i16 = this.f78008e;
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f78007d;
        if (!z16) {
            t8Var.a(i16, null);
            return;
        }
        HashMap map = new HashMap();
        map.put("unreadRedCount", Integer.valueOf(jsApiGamelifeManager$GetGameLifeRedCountData.f74101d));
        t8Var.a(i16, this.f78009f.r("ok", map));
    }
}
