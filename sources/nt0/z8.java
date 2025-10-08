package nt0;

import wq4.j74;
import wq4.k74;

/* loaded from: classes.dex */
public final class z8 extends com.tencent.mm.modelbase.i {
    public z8(String query, String region) {
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(region, "region");
        j74 j74Var = new j74();
        j74Var.f402151e = query;
        j74Var.f402152f = region;
        j74Var.f402150d = rg0.j1.b().h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMVisionRelatedWordCgi", "req >> " + j74Var.f402151e + ", " + j74Var.f402152f + ", " + j74Var.f402150d, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = j74Var;
        lVar.f66575b = new k74();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmvision_relatedword";
        lVar.f66577d = 4083;
        k(lVar.a());
    }
}
