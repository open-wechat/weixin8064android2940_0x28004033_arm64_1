package rb2;

import g32.i4;
import org.json.JSONObject;
import wq4.kd;
import wq4.oh5;
import wq4.tn1;
import wq4.un1;

/* loaded from: classes.dex */
public final class x0 extends y {

    /* renamed from: u */
    public final JSONObject f344074u;

    public x0(String str, long j16, long j17) {
        super(null, 1, null);
        this.f344074u = new JSONObject();
        tn1 tn1Var = new tn1();
        tn1Var.set(1, i4.f235504a.b(7875, this.f338750n));
        tn1Var.set(2, str);
        tn1Var.set(3, Long.valueOf(j16));
        tn1Var.set(4, Long.valueOf(j17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = tn1Var;
        un1 un1Var = new un1();
        un1Var.set(0, new kd());
        kd kdVar = (kd) un1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = un1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetroommanager";
        lVar.f66577d = 7875;
        k(lVar.a());
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f344074u;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        un1 resp = (un1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveGetRoomManager", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
