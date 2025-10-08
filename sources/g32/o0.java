package g32;

import wq4.al2;
import wq4.b11;
import wq4.c11;
import wq4.kd;
import wq4.kg1;
import wq4.oh5;

/* loaded from: classes9.dex */
public final class o0 extends qp2.j {

    /* renamed from: t */
    public final kg1 f235602t;

    /* renamed from: u */
    public final String f235603u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(byte[] bArr, kg1 boxId, com.tencent.mm.protobuf.g gVar, long j16, long j17, String anchorUserName, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(boxId, "boxId");
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        this.f235602t = boxId;
        this.f235603u = "Finder.CgiFinderGetFriendBoxLiveMsg";
        b11 b11Var = new b11();
        b11Var.f395237d = i4.f235504a.b(11261, al2Var);
        b11Var.f395238e = com.tencent.mm.protobuf.g.b(bArr);
        b11Var.f395239f = boxId;
        b11Var.f395240g = gVar;
        b11Var.f395241h = j16;
        b11Var.f395242i = j17;
        b11Var.f395243m = anchorUserName;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = b11Var;
        c11 c11Var = new c11();
        c11Var.setBaseResponse(new kd());
        kd baseResponse = c11Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = c11Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetfriendboxlivemsg";
        lVar.f66577d = 11261;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetFriendBoxLiveMsg", "CgiFinderGetFriendBoxLiveMsg init ", null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        c11 resp = (c11) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235603u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
