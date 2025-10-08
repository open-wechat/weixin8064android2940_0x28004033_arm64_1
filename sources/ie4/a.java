package ie4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.j13;
import wq4.k13;

/* loaded from: classes2.dex */
public class a extends h1 {
    public a() {
        l lVar = new l();
        lVar.f66574a = new j13();
        lVar.f66575b = new k13();
        lVar.f66576c = "/cgi-bin/mmpay-bin/tenpay/getbalancemenu";
        lVar.f66577d = 2567;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiGetBalanceMenu", "get balance menu", null);
    }
}
