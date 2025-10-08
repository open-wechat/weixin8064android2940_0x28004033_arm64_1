package pf4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.o75;
import wq4.x75;

/* loaded from: classes4.dex */
public class b extends h1 {
    public b(String str, String str2, int i16, String str3) {
        x75 x75Var = new x75();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        x75Var.f414072d = str;
        x75Var.f414073e = str2;
        x75Var.f414074f = i16;
        x75Var.f414075g = str3;
        lVar.f66574a = x75Var;
        lVar.f66575b = new o75();
        lVar.f66577d = 1923;
        lVar.f66576c = "/cgi-bin/mmpay-bin/tenpay/realnamesendsms";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiRealnameSendSms", "send sms: %s, %s, isRetry: %s", str2, str, Integer.valueOf(i16));
    }
}
