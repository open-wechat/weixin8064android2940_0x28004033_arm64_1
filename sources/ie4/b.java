package ie4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.mt;
import wq4.nt;

/* loaded from: classes4.dex */
public class b extends h1 {
    public b(long j16, String str, String str2) {
        l lVar = new l();
        mt mtVar = new mt();
        mtVar.f405135d = j16;
        mtVar.f405136e = str;
        mtVar.f405137f = str2;
        lVar.f66574a = mtVar;
        lVar.f66575b = new nt();
        lVar.f66576c = "/cgi-bin/mmpay-bin/tenpay/getfreefeedetail";
        lVar.f66577d = 1236;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiGetFreeFeeDetail", "get free fee detail: %s, %s, %s", Long.valueOf(j16), str, str2);
    }
}
