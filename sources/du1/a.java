package du1;

import wq4.ad4;
import wq4.bd4;

/* loaded from: classes2.dex */
public final class a extends com.tencent.mm.modelbase.i {
    public a(String productId, int i16) {
        kotlin.jvm.internal.o.g(productId, "productId");
        bd4 bd4Var = new bd4();
        ad4 ad4Var = new ad4();
        ad4Var.f394667d = productId;
        ad4Var.f394668e = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ad4Var;
        lVar.f66575b = bd4Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/modemotionrecord";
        lVar.f66577d = 11357;
        k(lVar.a());
    }
}
