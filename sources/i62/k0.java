package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.q52;
import wq4.r52;
import wq4.s52;

/* loaded from: classes3.dex */
public final class k0 extends qp2.j {

    /* renamed from: v */
    public static final j0 f267332v = new j0(null);

    /* renamed from: t */
    public final String f267333t;

    /* renamed from: u */
    public final String f267334u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(String cgiUri, int i16, com.tencent.mm.protobuf.f req, q52 baseRequest, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(cgiUri, "cgiUri");
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(baseRequest, "baseRequest");
        this.f267333t = cgiUri;
        this.f267334u = "Finder.CgiFinderLiveTransferBuffer";
        r52 r52Var = new r52();
        r52Var.set(1, i4.f235504a.b(i16, al2Var));
        r52Var.set(2, baseRequest);
        r52Var.set(3, j42.b.a(req));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = r52Var;
        s52 s52Var = new s52();
        s52Var.set(0, new kd());
        kd kdVar = (kd) s52Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = s52Var;
        lVar.f66576c = cgiUri;
        lVar.f66577d = i16;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveTransferBuffer", "init cgiUri:" + cgiUri + ", cgiNumber:" + i16 + ", baseRequest:" + ah0.b0.g(baseRequest), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        s52 resp = (s52) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267334u, "[onCgiBack] cgiUri:" + this.f267333t + " errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
