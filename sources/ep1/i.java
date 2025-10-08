package ep1;

import wq4.wt;
import wq4.xt;

/* loaded from: classes4.dex */
public class i extends com.tencent.mm.wallet_core.model.h1 {
    public i(int i16, String str, String str2, boolean z16, String str3, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiF2fShortTermQrcode", "fee:%s\uff0cfee_type:%s\uff0cdesc:%s\uff0c payer_desc_required\uff1a%s, payer_desc_placeholder\uff1a%s, scene:%s", Integer.valueOf(i16), str, str2, Boolean.valueOf(z16), str3, Integer.valueOf(i17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        wt wtVar = new wt();
        wtVar.f413706f = str2;
        wtVar.f413704d = i16 + "";
        wtVar.f413705e = str;
        wtVar.f413707g = z16;
        wtVar.f413708h = str3;
        wtVar.f413709i = i17;
        lVar.f66574a = wtVar;
        lVar.f66575b = new xt();
        lVar.f66577d = 1729;
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2fshorttermqrcode";
        k(lVar.a());
    }
}
