package g32;

import java.util.List;
import wq4.al2;
import wq4.bl1;
import wq4.cl1;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes9.dex */
public final class h0 extends qp2.j {

    /* renamed from: t */
    public final List f235474t;

    /* renamed from: u */
    public final String f235475u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(byte[] bArr, long j16, long j17, List boxList, String anchorUserName, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(boxList, "boxList");
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        this.f235474t = boxList;
        this.f235475u = "Finder.CgiFinderGetBoxMsgTips";
        bl1 bl1Var = new bl1();
        bl1Var.f395682d = i4.f235504a.b(11382, al2Var);
        bl1Var.f395683e = com.tencent.mm.protobuf.g.b(bArr);
        bl1Var.f395684f = j16;
        bl1Var.f395685g = j17;
        bl1Var.f395686h.addAll(boxList);
        bl1Var.f395687i = anchorUserName;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = bl1Var;
        cl1 cl1Var = new cl1();
        cl1Var.setBaseResponse(new kd());
        kd baseResponse = cl1Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = cl1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetboxmsgtips";
        lVar.f66577d = 11382;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetBoxMsgTips", "CgiFinderGetBoxMsgTips init ", null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        cl1 resp = (cl1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235475u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
