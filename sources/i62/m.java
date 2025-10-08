package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.mj1;
import wq4.nj1;
import wq4.oh5;

/* loaded from: classes.dex */
public final class m extends qp2.j {

    /* renamed from: t */
    public final String f267337t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String anchorFinderUserName, com.tencent.mm.protobuf.g gVar, long j16, long j17, String str, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(anchorFinderUserName, "anchorFinderUserName");
        this.f267337t = "CgiFinderLiveFanClubGetIntimacy";
        mj1 mj1Var = new mj1();
        mj1Var.set(1, i4.f235504a.a(5985));
        mj1Var.set(2, anchorFinderUserName);
        mj1Var.set(3, gVar);
        mj1Var.set(5, Long.valueOf(j16));
        mj1Var.set(4, Long.valueOf(j17));
        mj1Var.set(6, str);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = mj1Var;
        nj1 nj1Var = new nj1();
        nj1Var.set(0, new kd());
        kd kdVar = (kd) nj1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = nj1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivefanclubgetintimacy";
        lVar.f66577d = 5985;
        k(lVar.a());
        m2.j("CgiFinderLiveFanClubGetIntimacy", "init " + mj1Var.getString(2) + ',' + mj1Var.getByteString(3) + ',' + mj1Var.getLong(5) + ',' + mj1Var.getLong(4), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        nj1 resp = (nj1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267337t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + ' ' + ah0.b0.g(resp), null);
    }
}
