package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.ba1;
import wq4.kd;
import wq4.na1;
import wq4.oa1;
import wq4.oh5;
import wq4.oj1;

/* loaded from: classes.dex */
public final class e extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f267313t;

    /* renamed from: u, reason: collision with root package name */
    public final na1 f267314u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i16, oj1 info, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(info, "info");
        this.f267313t = "Finder.CgiFinderLiveAnchorOpFanClub";
        na1 na1Var = new na1();
        this.f267314u = na1Var;
        na1Var.set(1, i4.f235504a.a(6632));
        na1Var.set(2, np2.c.f(al2Var));
        na1Var.set(3, Integer.valueOf(i16));
        na1Var.set(4, info);
        A();
    }

    public final void A() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        na1 na1Var = this.f267314u;
        lVar.f66574a = na1Var;
        oa1 oa1Var = new oa1();
        oa1Var.set(0, new kd());
        kd kdVar = (kd) oa1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = oa1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveanchoropfanclub";
        lVar.f66577d = 6632;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("init ");
        sb6.append(na1Var.getString(2));
        sb6.append(',');
        sb6.append(na1Var.getInteger(3));
        sb6.append(',');
        oj1 oj1Var = (oj1) na1Var.getCustom(4);
        sb6.append(oj1Var != null ? oj1Var.getString(0) : null);
        m2.j(this.f267313t, sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        oa1 resp = (oa1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267313t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i16, ba1 customGiftInfo, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(customGiftInfo, "customGiftInfo");
        this.f267313t = "Finder.CgiFinderLiveAnchorOpFanClub";
        na1 na1Var = new na1();
        this.f267314u = na1Var;
        na1Var.set(1, i4.f235504a.a(6632));
        na1Var.set(2, np2.c.f(al2Var));
        na1Var.set(3, Integer.valueOf(i16));
        na1Var.set(5, customGiftInfo);
        A();
    }
}
