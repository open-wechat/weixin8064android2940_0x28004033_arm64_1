package g32;

import wq4.y43;
import wq4.z43;

/* loaded from: classes8.dex */
public final class u3 extends com.tencent.mm.modelbase.i {
    public u3(double d16, double d17) {
        y43 y43Var = new y43();
        y43Var.f414891e = d16;
        y43Var.f414890d = d17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = y43Var;
        lVar.f66575b = new z43();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getcurlocation";
        lVar.f66577d = 665;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.GetCurrentLocation", "onCgiBack errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str, null);
    }
}
