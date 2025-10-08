package my2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.q5;
import wq4.r5;

/* loaded from: classes2.dex */
public final class a extends com.tencent.mm.modelbase.i {
    public a() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new q5();
        lVar.f66575b = new r5();
        lVar.f66577d = 6939;
        lVar.f66576c = "/cgi-bin/micromsg-bin/get_ilink_auth_code";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        r5 resp = (r5) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("MicroMsg.GetIlinkAuthCode", "AffILinkAuthCodeCgi errType:" + i16 + " errCode:" + i17 + " errMsg:" + str, null);
        StringBuilder sb6 = new StringBuilder("AffILinkAuthCodeCgi ret:");
        com.tencent.mm.protobuf.g gVar = resp.f408744d;
        sb6.append(gVar != null ? gVar.i() : null);
        sb6.append(", ");
        com.tencent.mm.protobuf.g gVar2 = resp.f408745e;
        sb6.append(gVar2 != null ? gVar2.i() : null);
        m2.j("MicroMsg.GetIlinkAuthCode", sb6.toString(), null);
    }
}
