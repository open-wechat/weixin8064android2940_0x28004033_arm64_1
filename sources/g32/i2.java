package g32;

import wq4.al2;
import wq4.ci2;
import wq4.di2;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class i2 extends qp2.j {

    /* renamed from: t */
    public final int f235498t;

    /* renamed from: u */
    public final int f235499u;

    /* renamed from: v */
    public final com.tencent.mm.protobuf.g f235500v;

    public i2(int i16, int i17, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, al2 al2Var) {
        super(null, null, 3, null);
        this.f235498t = i16;
        this.f235499u = i17;
        this.f235500v = gVar;
        ci2 ci2Var = new ci2();
        ci2Var.set(1, i4.f235504a.b(22042, al2Var));
        ci2Var.set(4, Integer.valueOf(i17));
        ci2Var.set(2, gVar2);
        ci2Var.set(3, gVar);
        di2 di2Var = new di2();
        di2Var.set(0, new kd());
        kd kdVar = (kd) di2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ci2Var;
        lVar.f66575b = di2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderposttipsstream";
        lVar.f66577d = 22042;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderPostTipsStream", "init, scene:" + i17 + " pullType:" + i16 + " lastBuffer:" + gVar, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        di2 resp = (di2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderPostTipsStream", "[onCgiBack] scene:" + this.f235499u + " pullType:" + this.f235498t + " errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " resp.`object`.size:" + resp.getList(1).size() + " lastBuffer:" + this.f235500v + " resp.last_buffer:" + resp.getByteString(3), null);
    }
}
