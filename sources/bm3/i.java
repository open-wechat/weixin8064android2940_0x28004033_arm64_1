package bm3;

import java.util.LinkedList;
import kotlin.jvm.internal.o;
import yq4.b0;
import yq4.c0;

/* loaded from: classes4.dex */
public final class i extends com.tencent.mm.modelbase.i {
    public i(LinkedList ringbackLists) {
        o.g(ringbackLists, "ringbackLists");
        b0 b0Var = new b0();
        b0Var.f438695d = ringbackLists;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = b0Var;
        lVar.f66575b = new c0();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getringbackdetail";
        lVar.f66577d = 6296;
        k(lVar.a());
    }
}
