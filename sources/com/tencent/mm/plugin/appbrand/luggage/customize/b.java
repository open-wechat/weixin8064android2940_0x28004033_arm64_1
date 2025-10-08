package com.tencent.mm.plugin.appbrand.luggage.customize;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appstorage.p1;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public class b implements vd.a {
    public void a(String appId) {
        com.tencent.mm.plugin.appbrand.appstorage.n nVarFa = h9.fa();
        nVarFa.getClass();
        for (int i16 = 0; i16 <= z1.f71927a; i16++) {
            nVarFa.b(i16, appId);
        }
        long jLongValue = new rj.v(((s11.e) n0.c(s11.e.class)).t3(appId)).longValue();
        com.tencent.mm.plugin.appbrand.appstorage.f0.f71774h.a(jLongValue).a(appId);
        com.tencent.mm.plugin.appbrand.appstorage.e eVar = com.tencent.mm.plugin.appbrand.appstorage.f.f71766i;
        kotlin.jvm.internal.o.g(appId, "appId");
        new com.tencent.mm.plugin.appbrand.appstorage.f(jLongValue, appId, "", null).a(appId);
        t11.b bVar = (t11.b) h9.Ma(t11.b.class);
        if (bVar != null) {
            nh5.a.g(null, a3.q());
            t11.c cVar = new t11.c();
            cVar.field_appId = appId;
            bVar.delete(cVar, "appId");
        }
        com.tencent.mm.plugin.appbrand.appstorage.h.f71787a.a(jLongValue, appId);
    }

    public p1 b(String str, int i16, String str2) {
        if (i16 == 2) {
            return com.tencent.mm.plugin.appbrand.appstorage.f0.f71774h.a(new rj.v(((s11.e) n0.c(s11.e.class)).t3(str)).longValue());
        }
        if (i16 == 4) {
            com.tencent.mm.plugin.appbrand.appstorage.f0 f0VarA = com.tencent.mm.plugin.appbrand.appstorage.f0.f71774h.a(new rj.v(((s11.e) n0.c(s11.e.class)).t3(str)).longValue());
            return com.tencent.mm.plugin.appbrand.appstorage.f.f71766i.b(new rj.v(((s11.e) n0.c(s11.e.class)).t3(str)).longValue(), str, str2, f0VarA);
        }
        if (i16 != 5) {
            return com.tencent.mm.plugin.appbrand.appstorage.f0.f71774h.a(new rj.v(((s11.e) n0.c(s11.e.class)).t3(str)).longValue());
        }
        return com.tencent.mm.plugin.appbrand.appstorage.f.f71766i.b(new rj.v(((s11.e) n0.c(s11.e.class)).t3(str)).longValue(), str, str2, null);
    }
}
