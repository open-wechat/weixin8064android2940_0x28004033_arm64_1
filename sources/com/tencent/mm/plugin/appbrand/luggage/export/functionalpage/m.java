package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.o0;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.za;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class m extends com.tencent.mm.plugin.appbrand.page.a {
    public m(n nVar) {
        super(nVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a
    public za U(Context context) {
        return new jd.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, db1.d
    public boolean a(int i16, String str) {
        Objects.requireNonNull((n) F());
        ((n) F()).getRuntime().X2.a((x) F(), i16, str);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, com.tencent.mm.plugin.appbrand.page.w6
    public boolean k(String str, qd qdVar) {
        ((n) F()).p(new l(this));
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, db1.d
    public Map p() {
        HashMap map = new HashMap(o0.e());
        for (com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var : ph5.c0.i(new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.p(), new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.s(), new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.v(), new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.y())) {
            map.put(j0Var.k(), j0Var);
        }
        return map;
    }
}
