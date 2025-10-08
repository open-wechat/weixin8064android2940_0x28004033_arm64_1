package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.pl1;
import wq4.ql1;

/* loaded from: classes.dex */
public final class n extends qp2.j {

    /* renamed from: t */
    public final String f267342t;

    public n(com.tencent.mm.protobuf.g gVar, long j16, long j17, com.tencent.mm.protobuf.g gVar2, int i16, al2 al2Var, int i17, int i18) {
        super(al2Var, null, 2, null);
        this.f267342t = "CgiFinderLiveFanClubMember";
        pl1 pl1Var = new pl1();
        pl1Var.set(1, i4.f235504a.a(6282));
        pl1Var.set(2, np2.c.f(al2Var));
        pl1Var.set(3, gVar);
        pl1Var.set(4, Long.valueOf(j16));
        pl1Var.set(5, Long.valueOf(j17));
        pl1Var.set(6, gVar2);
        pl1Var.set(7, Integer.valueOf(i16));
        pl1Var.set(8, Integer.valueOf(i17));
        pl1Var.set(9, Integer.valueOf(i18));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = pl1Var;
        ql1 ql1Var = new ql1();
        ql1Var.set(0, new kd());
        kd kdVar = (kd) ql1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ql1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetfanclubmembers";
        lVar.f66577d = 6282;
        k(lVar.a());
        m2.j("CgiFinderLiveFanClubMember", "init " + pl1Var.getString(2) + ',' + pl1Var.getByteString(3) + ',' + pl1Var.getLong(4) + ',' + pl1Var.getLong(5) + ',' + pl1Var.getByteString(6) + ',' + pl1Var.getInteger(7), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ql1 resp = (ql1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267342t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " size=" + resp.getList(4).size() + " thread=" + Thread.currentThread(), null);
    }
}
