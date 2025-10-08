package pf4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.r75;
import wq4.s75;

/* loaded from: classes4.dex */
public class c extends h1 {
    public c(String str, String str2, String str3, String str4) {
        r75 r75Var = new r75();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        r75Var.f408831e = str2;
        r75Var.f408832f = str3;
        r75Var.f408830d = str;
        r75Var.f408833g = str4;
        lVar.f66574a = r75Var;
        lVar.f66575b = new s75();
        lVar.f66577d = 2752;
        lVar.f66576c = "/cgi-bin/mmpay-bin/tenpay/realnameverifysms";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiRealnameVerifySms", "verify sms: %s, %s, reqkey: %s", str3, str2, str);
    }
}
