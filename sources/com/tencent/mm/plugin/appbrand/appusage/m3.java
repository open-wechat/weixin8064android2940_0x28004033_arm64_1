package com.tencent.mm.plugin.appbrand.appusage;

import java.util.List;
import wq4.dg6;
import wq4.eg6;

/* loaded from: classes4.dex */
public final class m3 extends com.tencent.mm.modelbase.i {
    public m3(List opList, int i16) {
        kotlin.jvm.internal.o.g(opList, "opList");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66575b = new eg6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/updatestarrecord";
        lVar.f66577d = 1839;
        dg6 dg6Var = new dg6();
        dg6Var.f397360e.addAll(opList);
        dg6Var.f397359d = i16;
        lVar.f66574a = dg6Var;
        k(lVar.a());
    }
}
