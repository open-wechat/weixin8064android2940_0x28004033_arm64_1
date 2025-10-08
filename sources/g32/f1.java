package g32;

import wq4.al2;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class f1 extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(String finderUsername, com.tencent.mm.protobuf.g gVar, al2 al2Var, String str, String str2) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        gf5.g5 g5Var = new gf5.g5();
        g5Var.f240241d = finderUsername;
        boolean[] zArr = g5Var.f240246i;
        zArr[2] = true;
        g5Var.f240243f = gVar;
        zArr[4] = true;
        g5Var.f240244g = str == null ? "" : str;
        zArr[5] = true;
        g5Var.f240245h = str2;
        zArr[6] = true;
        lVar.f66574a = g5Var;
        gf5.h5 h5Var = new gf5.h5();
        h5Var.BaseResponse = new kd();
        h5Var.f240561g[1] = true;
        kd baseResponse = h5Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = h5Var;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmec_getfinderhomepageproducttab";
        lVar.f66577d = 21912;
        k(lVar.a());
    }
}
