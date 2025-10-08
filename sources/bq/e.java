package bq;

import wq4.q53;
import wq4.r53;

/* loaded from: classes4.dex */
public final class e extends com.tencent.mm.modelbase.i {
    public e(String productId) {
        kotlin.jvm.internal.o.g(productId, "productId");
        q53 q53Var = new q53();
        r53 r53Var = new r53();
        q53Var.f408041d = productId;
        q53Var.f408043f = -1;
        q53Var.f408042e = 3;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = q53Var;
        lVar.f66575b = r53Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getemotiondetail";
        lVar.f66577d = 412;
        k(lVar.a());
    }
}
