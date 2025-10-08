package rb2;

import wq4.c21;
import wq4.d21;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes3.dex */
public final class g0 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final f0 f343962u;

    /* renamed from: v, reason: collision with root package name */
    public final String f343963v;

    public g0(rq0 rq0Var, String str, byte[] bArr, byte[] bArr2, byte[] bArr3, f0 f0Var) {
        super(null, 1, null);
        this.f343962u = f0Var;
        this.f343963v = "Finder.CgiFinderLiveCandidate";
        c21 c21Var = new c21();
        c21Var.set(1, rq0Var);
        c21Var.set(2, str);
        c21Var.set(4, com.tencent.mm.protobuf.g.b(bArr));
        c21Var.set(3, com.tencent.mm.protobuf.g.b(bArr3));
        c21Var.set(5, com.tencent.mm.protobuf.g.b(bArr2));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = c21Var;
        d21 d21Var = new d21();
        d21Var.set(0, new kd());
        kd kdVar = (kd) d21Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = d21Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetlivemiccandidatelist";
        lVar.f66577d = 6845;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        d21 resp = (d21) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343963v, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        f0 f0Var = this.f343962u;
        if (f0Var != null) {
            f0Var.a(i16, i17, str, resp);
        }
    }
}
