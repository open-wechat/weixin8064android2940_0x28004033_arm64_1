package rb2;

import g32.i4;
import qb2.nc;
import wq4.ct1;
import wq4.dt1;
import wq4.kd;
import wq4.ms0;
import wq4.oh5;

/* loaded from: classes3.dex */
public final class f1 extends qp2.j {

    /* renamed from: u */
    public static final e1 f343955u = new e1(null);

    /* renamed from: t */
    public final ms0 f343956t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(long j16, long j17, int i16, ms0 cmdItem) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(cmdItem, "cmdItem");
        this.f343956t = cmdItem;
        ct1 ct1Var = new ct1();
        ct1Var.set(2, Long.valueOf(j16));
        ct1Var.set(3, Long.valueOf(j17));
        ct1Var.set(4, Integer.valueOf(i16));
        ct1Var.set(1, i4.f235504a.b(4175, null));
        ct1Var.getList(5).add(cmdItem);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ct1Var;
        dt1 dt1Var = new dt1();
        dt1Var.set(0, new kd());
        kd kdVar = (kd) dt1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = dt1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivemodbasicinfo";
        lVar.f66577d = 4175;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveModBasicInfo", "liveId " + j16 + ", objectId " + ah0.v.t(j17) + ",scene:" + i16, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        dt1 resp = (dt1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveModBasicInfo", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        if (this.f343956t.getInteger(0) == 7) {
            b32.g gVar = b32.h.f11556a;
            tb2.e eVar = nc.E;
            b32.s1 s1VarB = gVar.b(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444185n : null);
            if (s1VarB != null) {
                tb2.e eVar2 = nc.E;
                s1VarB.field_liveRoomImg = eVar2 != null ? ((zd2.v0) eVar2.a(zd2.v0.class)).k4() : null;
                gVar.j(s1VarB);
            }
        }
    }
}
