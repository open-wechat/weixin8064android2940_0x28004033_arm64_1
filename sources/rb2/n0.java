package rb2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import g32.i4;
import wq4.jk1;
import wq4.kd;
import wq4.kk1;
import wq4.oh5;
import wq4.zx2;

/* loaded from: classes.dex */
public final class n0 extends qp2.j {

    /* renamed from: t */
    public final String f344015t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(int i16, int i17, tb2.e buContext, zx2 info) {
        super(null, null, 2, null);
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(info, "info");
        this.f344015t = "Finder.CgiFinderLiveGamePopScene";
        jk1 jk1Var = new jk1();
        jk1Var.set(1, i4.f235504a.b(6965, this.f338750n));
        jk1Var.set(2, Integer.valueOf(i16));
        jk1Var.set(3, Integer.valueOf(i17));
        jk1Var.set(4, Long.valueOf(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0)));
        FinderObject finderObject = ((zd2.v0) buContext.a(zd2.v0.class)).f444180m;
        jk1Var.set(5, Long.valueOf(finderObject != null ? finderObject.getId() : -1L));
        jk1Var.set(6, info.getString(0));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = jk1Var;
        kk1 kk1Var = new kk1();
        kk1Var.set(0, new kd());
        kd kdVar = (kd) kk1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = kk1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegamepopscene";
        lVar.f66577d = 6965;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveGamePopScene", "init scene:" + i16, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        kk1 resp = (kk1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f344015t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
