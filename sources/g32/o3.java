package g32;

import wq4.rs2;
import wq4.ss2;

/* loaded from: classes2.dex */
public final class o3 extends zo.d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(String posterUsername, String clientId, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2) {
        super(null, 1, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(posterUsername, "posterUsername");
        kotlin.jvm.internal.o.g(clientId, "clientId");
        rs2 rs2Var = new rs2();
        rs2Var.set(1, i4.f235504a.a(12253));
        rs2Var.set(2, posterUsername);
        rs2Var.set(3, clientId);
        rs2Var.set(4, gVar);
        rs2Var.set(5, gVar2);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderuploadpostproject";
        lVar.f66577d = 7143;
        lVar.f66574a = rs2Var;
        lVar.f66575b = new ss2();
        k(lVar.a());
        vc5.g.c("cgiFinderUploadPostProject", "posterUsername:" + posterUsername + ", clientId:" + clientId + ", timeline:" + gVar + ", assetInfoChain:" + gVar2);
    }
}
