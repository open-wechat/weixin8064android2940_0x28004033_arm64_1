package ep1;

import wq4.qu;
import wq4.ru;

/* loaded from: classes10.dex */
public class n extends com.tencent.mm.wallet_core.model.h1 {
    public n(double d16, String str, String str2, String str3, String str4, String str5, com.tencent.mm.protobuf.g gVar, String str6, boolean z16, String str7) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiSaveQrcodeMch", "CgiSaveQrcodeMch request ", null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        qu quVar = new qu();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(com.tencent.mm.wallet_core.ui.r1.k0(d16 + "", "100"));
        sb6.append("");
        quVar.f408489d = sb6.toString();
        quVar.f408490e = str;
        quVar.f408491f = str2;
        quVar.f408492g = str3;
        quVar.f408493h = str4;
        quVar.f408494i = str5;
        quVar.f408495m = gVar;
        quVar.f408496n = str6;
        quVar.f408497o = z16;
        quVar.f408498p = str7;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiSaveQrcodeMch", "fee\uff1a%s desc:%s desc_required:%s descPlaceholder:%s", Double.valueOf(d16), str6, Boolean.valueOf(z16), str7);
        lVar.f66574a = quVar;
        lVar.f66575b = new ru();
        lVar.f66576c = "/cgi-bin/mmpay-bin/sjtsaveqrcheck";
        lVar.f66577d = 5166;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }
}
