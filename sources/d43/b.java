package d43;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.kb3;
import wq4.lb3;

/* loaded from: classes4.dex */
public class b extends h1 {
    public b(int i16, int i17, int i18, int i19) {
        kb3 kb3Var = new kb3();
        kb3Var.f403017d = i16;
        kb3Var.f403018e = i17;
        kb3Var.f403019f = i18;
        kb3Var.f403020g = i19;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = kb3Var;
        lVar.f66575b = new lb3();
        lVar.f66577d = 2680;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getpayfunctionswitchlist";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 1;
        k(lVar.a());
        m2.j("MicroMsg.CgiGetPayFunctionSwitchList", "TpaCountry: %s", Integer.valueOf(i16));
    }
}
