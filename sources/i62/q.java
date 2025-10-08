package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.hl1;
import wq4.il1;
import wq4.kd;
import wq4.oh5;
import wq4.uh1;

/* loaded from: classes3.dex */
public final class q extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f267345t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(long j16, long j17, String finderUserName, int i16, com.tencent.mm.protobuf.g gVar, uh1 uh1Var, p pVar) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        this.f267345t = "Finder.CgiFinderLiveGetContact";
        hl1 hl1Var = new hl1();
        hl1Var.set(2, Long.valueOf(j16));
        hl1Var.set(3, Long.valueOf(j17));
        hl1Var.set(4, finderUserName);
        hl1Var.set(1, i4.f235504a.a(6678));
        hl1Var.set(7, gVar);
        hl1Var.set(5, Integer.valueOf(i16));
        hl1Var.set(8, uh1Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = hl1Var;
        il1 il1Var = new il1();
        il1Var.set(0, new kd());
        kd kdVar = (kd) il1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = il1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetcontact";
        lVar.f66577d = 6678;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveGetContact", "init " + hl1Var.getLong(2) + ',' + hl1Var.getString(4) + ',' + hl1Var.getInteger(5), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        il1 resp = (il1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267345t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
