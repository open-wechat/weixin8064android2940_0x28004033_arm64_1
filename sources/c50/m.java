package c50;

import bv4.n0;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.w9;

/* loaded from: classes4.dex */
public final class m implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (rg0.j1.a()) {
            d63.n nVar = (d63.n) n0.c(d63.n.class);
            nVar.getClass();
            e4 e4Var = d63.n.f208411o;
            if (e4Var != null) {
                e4Var.d();
                d63.n.f208411o.c(86400000L, 86400000L);
            }
            try {
                if (i16 != 0 || i17 != 0) {
                    nVar.f208419i = 60L;
                    m2.e("MicroMsg.SimcardService", "CheckMobileSimType error:(" + i16 + "," + i17 + ")", null);
                    nVar.ga(nVar.f208415e, 2);
                    return;
                }
                w9 w9Var = (w9) n1Var;
                nVar.f208414d = true;
                nVar.f208416f = w9Var.f314522g;
                int i18 = w9Var.f314523h;
                nVar.f208417g = i18;
                nVar.f208415e = w9Var.f314521f;
                long j16 = w9Var.f314524i;
                if (j16 < 60 || j16 > 86400) {
                    nVar.f208419i = 28800L;
                } else {
                    nVar.f208419i = j16;
                }
                m2.j("MicroMsg.SimcardService", "CheckMobileSIMTypeResp type[%d], productType[%d], businessFlag[%d] expiredTime[%d]", Integer.valueOf(i18), Integer.valueOf(nVar.f208416f), Integer.valueOf(nVar.f208415e), Integer.valueOf(w9Var.f314524i));
                nVar.ga(nVar.f208415e, 3);
            } catch (Throwable th6) {
                m2.n("MicroMsg.SimcardService", th6, "[-] CheckMobileSimType error.", new Object[0]);
            }
        }
    }
}
