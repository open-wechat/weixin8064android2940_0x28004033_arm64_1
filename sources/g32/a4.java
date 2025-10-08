package g32;

import p62.pb;
import wq4.fy1;
import wq4.kd;
import wq4.oh5;
import wq4.r12;
import wq4.vn1;
import wq4.wn1;

/* loaded from: classes2.dex */
public final class a4 extends qp2.j {

    /* renamed from: t */
    public com.tencent.mm.modelbase.o f235361t;

    public a4(long j16) {
        super(null, null, 3, null);
        vn1 vn1Var = new vn1();
        vn1Var.set(1, i4.f235504a.a(8350));
        vn1Var.set(2, Long.valueOf(j16));
        vn1Var.set(3, Integer.valueOf(pb.f325060b));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = vn1Var;
        wn1 wn1Var = new wn1();
        wn1Var.set(0, new kd());
        kd kdVar = (kd) wn1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = wn1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetshareqrcode";
        lVar.f66577d = 8350;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f235361t = oVarA;
        k(oVarA);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        fy1 fy1Var;
        wn1 resp = (wn1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.modelbase.o oVar = this.f235361t;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("rr");
            throw null;
        }
        com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveGetShareQRCodeResponse");
        r12 r12Var = (r12) ((wn1) fVar2).getCustom(1);
        if (r12Var == null || (fy1Var = (fy1) r12Var.getCustom(6)) == null) {
            return;
        }
        pb.f325059a.c(fy1Var.getInteger(2), fy1Var.getBoolean(1), fy1Var.getList(0));
    }
}
