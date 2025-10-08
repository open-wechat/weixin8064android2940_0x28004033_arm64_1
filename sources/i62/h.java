package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.List;
import wq4.al2;
import wq4.ef1;
import wq4.ff1;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes.dex */
public final class h extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f267324t;

    /* renamed from: u, reason: collision with root package name */
    public final ef1 f267325u;

    public h(int i16, com.tencent.mm.protobuf.g gVar, long j16, long j17, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        this.f267324t = "CgiFinderLiveAudienceOpFanClub";
        ef1 ef1Var = new ef1();
        this.f267325u = ef1Var;
        ef1Var.set(1, i4.f235504a.a(4143));
        ef1Var.set(2, np2.c.f(al2Var));
        ef1Var.set(3, Integer.valueOf(i16));
        ef1Var.set(4, gVar);
        ef1Var.set(5, Long.valueOf(j16));
        ef1Var.set(6, Long.valueOf(j17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ef1Var;
        ff1 ff1Var = new ff1();
        ff1Var.set(0, new kd());
        kd kdVar = (kd) ff1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ff1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveaudienceopfanclub";
        lVar.f66577d = 4143;
        k(lVar.a());
        m2.j("CgiFinderLiveAudienceOpFanClub", "init " + ef1Var.getString(2) + ',' + ef1Var.getInteger(3) + ',' + ef1Var.getByteString(4) + ',' + ef1Var.getLong(5) + ',' + ef1Var.getLong(6), null);
    }

    @Override // qp2.j
    public List p() {
        return ph5.b0.c(new oh5.l("op_code", String.valueOf(this.f267325u.getInteger(3))));
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ff1 resp = (ff1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267324t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
