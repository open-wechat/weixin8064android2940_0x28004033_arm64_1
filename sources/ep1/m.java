package ep1;

import wq4.su;
import wq4.tu;

/* loaded from: classes10.dex */
public class m extends com.tencent.mm.modelbase.i {
    public m(double d16, String str, String str2, String str3, String str4, String str5, com.tencent.mm.protobuf.g gVar, String str6, boolean z16, String str7) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        su suVar = new su();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(com.tencent.mm.wallet_core.ui.r1.k0(d16 + "", "100"));
        sb6.append("");
        suVar.f410165d = sb6.toString();
        suVar.f410166e = str;
        suVar.f410167f = str2;
        suVar.f410168g = str3;
        suVar.f410169h = str4;
        suVar.f410170i = str5;
        suVar.f410171m = gVar;
        suVar.f410172n = str6;
        suVar.f410173o = z16;
        suVar.f410174p = str7;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiSaveQrcode", "fee\uff1a%s desc:%s desc_required:%s descPlaceholder:%s ", Double.valueOf(d16), str6, Boolean.valueOf(z16), str7);
        lVar.f66574a = suVar;
        lVar.f66575b = new tu();
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2fsaveqrcode";
        lVar.f66577d = 4461;
        lVar.f66588o = 2;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public /* bridge */ /* synthetic */ void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
    }
}
