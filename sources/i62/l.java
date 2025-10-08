package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.live.viewmodel.h9;
import com.tencent.mm.plugin.finder.live.viewmodel.i9;
import com.tencent.mm.plugin.finder.live.viewmodel.j9;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.jh1;
import wq4.kd;
import wq4.kh1;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes.dex */
public final class l extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f267335t;

    /* renamed from: u, reason: collision with root package name */
    public final k f267336u;

    public l(int i16, long j16, k kVar) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        this.f267335t = "Finder.CgiFinderLiveClearAliasRole";
        this.f267336u = kVar;
        jh1 jh1Var = new jh1();
        jh1Var.set(1, i4.f235504a.a(4020));
        jh1Var.set(2, Integer.valueOf(i16));
        jh1Var.getLong(3);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = jh1Var;
        kh1 kh1Var = new kh1();
        kh1Var.set(0, new kd());
        kd kdVar = (kd) kh1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = kh1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveclearaliasrole";
        lVar.f66577d = 4020;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("init live_identity:");
        rq0 rq0Var = (rq0) jh1Var.getCustom(1);
        sb6.append(rq0Var != null ? Integer.valueOf(rq0Var.getInteger(6)) : null);
        m2.j("Finder.CgiFinderLiveClearAliasRole", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        kh1 resp = (kh1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267335t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        k kVar = this.f267336u;
        if (i16 == 0 && i17 == 0) {
            if (kVar != null) {
                ah0.v.V(new i9(((j9) kVar).f110716a));
            }
        } else if (kVar != null) {
            ah0.v.V(new h9(i17, ((j9) kVar).f110716a));
        }
    }
}
