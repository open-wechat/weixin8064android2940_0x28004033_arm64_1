package rb2;

import g32.i4;
import org.json.JSONObject;
import wq4.kd;
import wq4.oh5;
import wq4.sz1;
import wq4.t81;
import wq4.ut1;
import wq4.vt1;

/* loaded from: classes2.dex */
public final class g1 extends y {

    /* renamed from: u */
    public final JSONObject f343964u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(String str, long j16, long j17, int i16, t81 t81Var, sz1 sz1Var, int i17, kotlin.jvm.internal.i iVar) {
        super(null, 1, null);
        t81Var = (i17 & 16) != 0 ? null : t81Var;
        sz1Var = (i17 & 32) != 0 ? null : sz1Var;
        this.f343964u = new JSONObject();
        ut1 ut1Var = new ut1();
        ut1Var.set(1, i4.f235504a.b(10497, this.f338750n));
        ut1Var.set(2, str);
        ut1Var.set(3, Long.valueOf(j16));
        ut1Var.set(4, Long.valueOf(j17));
        ut1Var.set(5, Integer.valueOf(i16));
        if (i16 == 2) {
            ut1Var.set(6, sz1Var != null ? j42.b.a(sz1Var) : null);
        } else {
            ut1Var.set(6, t81Var != null ? j42.b.a(t81Var) : null);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ut1Var;
        vt1 vt1Var = new vt1();
        vt1Var.set(0, new kd());
        kd kdVar = (kd) vt1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = vt1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivemodroommanager";
        lVar.f66577d = 10497;
        k(lVar.a());
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f343964u;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        vt1 resp = (vt1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveModRoomManager", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
