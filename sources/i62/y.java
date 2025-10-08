package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import qb2.nc;
import wq4.ja1;
import wq4.ka1;
import wq4.kd;
import wq4.oh5;
import zd2.v0;

/* loaded from: classes.dex */
public final class y extends qp2.j {

    /* renamed from: u */
    public static final /* synthetic */ int f267368u = 0;

    /* renamed from: t */
    public final String f267369t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(w promoteInfoReq) {
        super(null, null, 2, null);
        kotlin.jvm.internal.o.g(promoteInfoReq, "promoteInfoReq");
        this.f267369t = "Finder.CgiFinderLiveModPromoteInfo";
        ja1 ja1Var = new ja1();
        ja1Var.set(1, i4.f235504a.a(6254));
        long j16 = promoteInfoReq.f267363a;
        ja1Var.set(3, Long.valueOf(j16));
        long j17 = promoteInfoReq.f267364b;
        ja1Var.set(4, Long.valueOf(j17));
        tb2.e eVar = nc.E;
        ja1Var.set(2, eVar != null ? ((v0) eVar.a(v0.class)).f444185n : null);
        int i16 = promoteInfoReq.f267365c;
        ja1Var.set(5, Integer.valueOf(i16));
        ja1Var.set(6, promoteInfoReq.f267366d);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ja1Var;
        ka1 ka1Var = new ka1();
        ka1Var.set(0, new kd());
        kd kdVar = (kd) ka1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ka1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveanchormodpromoteinfolist";
        lVar.f66577d = 6254;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveModPromoteInfo", "init liveId:" + j17 + ", objectId:" + j16 + ", op_type" + i16, null);
        np2.b bVar = np2.b.f313277b;
        String string = ja1Var.getString(2);
        tb2.e eVar2 = nc.E;
        ah0.z.a(bVar, "livePromoteUserErr", kotlin.jvm.internal.o.b(string, eVar2 != null ? ((v0) eVar2.a(v0.class)).f444185n : null), null, "Finder.CgiFinderLiveModPromoteInfo", false, false, null, 116, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ka1 resp = (ka1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267369t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
        switch (i17) {
            case -200194:
            case -200193:
                ah0.v.V(x.f267367d);
                break;
        }
    }
}
