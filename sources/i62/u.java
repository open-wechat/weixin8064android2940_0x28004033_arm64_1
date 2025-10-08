package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import qb2.nc;
import wq4.da1;
import wq4.ea1;
import wq4.kd;
import wq4.oh5;
import zd2.v0;

/* loaded from: classes.dex */
public final class u extends qp2.j {

    /* renamed from: t */
    public final String f267357t;

    public u(long j16, long j17) {
        super(null, null, 2, null);
        this.f267357t = "Finder.CgiFinderLiveGetPromoteInfoList";
        da1 da1Var = new da1();
        da1Var.set(1, i4.f235504a.a(5250));
        da1Var.set(3, Long.valueOf(j16));
        da1Var.set(4, Long.valueOf(j17));
        tb2.e eVar = nc.E;
        da1Var.set(2, eVar != null ? ((v0) eVar.a(v0.class)).f444185n : null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = da1Var;
        ea1 ea1Var = new ea1();
        ea1Var.set(0, new kd());
        kd kdVar = (kd) ea1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ea1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveanchorgetpromoteinfolist";
        lVar.f66577d = 5250;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveGetPromoteInfoList", "init liveId:" + j17 + ", objectId:" + j16 + '}', null);
        np2.b bVar = np2.b.f313277b;
        String string = da1Var.getString(2);
        tb2.e eVar2 = nc.E;
        ah0.z.a(bVar, "livePromoteUserErr", kotlin.jvm.internal.o.b(string, eVar2 != null ? ((v0) eVar2.a(v0.class)).f444185n : null), null, "Finder.CgiFinderLiveGetPromoteInfoList", false, false, null, 116, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ea1 resp = (ea1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267357t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
        switch (i17) {
            case -200194:
            case -200193:
                ah0.v.V(t.f267353d);
                break;
        }
    }
}
