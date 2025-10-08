package su4;

import wq4.kd;
import wq4.o83;
import wq4.oh5;
import wq4.p83;

/* loaded from: classes10.dex */
public final class a extends com.tencent.mm.modelbase.i {
    public a(String lensId) {
        kotlin.jvm.internal.o.g(lensId, "lensId");
        o83 o83Var = new o83();
        p83 p83Var = new p83();
        o83Var.f406373d = lensId;
        kd kdVar = new kd();
        p83Var.BaseResponse = kdVar;
        kdVar.f403045e = new oh5();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = o83Var;
        lVar.f66575b = p83Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getlensinfo";
        lVar.f66577d = 3903;
        k(lVar.a());
    }
}
