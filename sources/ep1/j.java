package ep1;

import wq4.ut;
import wq4.vt;

/* loaded from: classes4.dex */
public class j extends com.tencent.mm.wallet_core.model.h1 {
    public j(int i16, String str, String str2, boolean z16, String str3, int i17, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiF2fShortTermQrcodeMch", "fee:%s\uff0cfee_type:%s\uff0cdesc:%s payer_desc_required\uff1a%s, payer_desc_placeholder\uff1a%s, scene:%s", Integer.valueOf(i16), str, str2, Boolean.valueOf(z16), str3, Integer.valueOf(i17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ut utVar = new ut();
        utVar.f411937f = str2;
        if (i16 == 0) {
            utVar.f411935d = "";
        } else {
            utVar.f411935d = i16 + "";
        }
        utVar.f411936e = str;
        utVar.f411938g = z16;
        utVar.f411939h = str3;
        utVar.f411940i = i17;
        utVar.f411941m = j16;
        lVar.f66574a = utVar;
        lVar.f66575b = new vt();
        lVar.f66577d = 4419;
        lVar.f66576c = "/cgi-bin/mmpay-bin/sjtgetshorttermmchqr";
        k(lVar.a());
    }
}
