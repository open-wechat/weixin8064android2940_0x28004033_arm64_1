package rf4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.re;
import wq4.se;

/* loaded from: classes4.dex */
public class p extends com.tencent.mm.wallet_core.model.h1 {
    public p(String str, String str2, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        re reVar = new re();
        reVar.f408981d = str;
        reVar.f408982e = str2;
        reVar.f408983f = linkedList;
        lVar.f66574a = reVar;
        lVar.f66575b = new se();
        lVar.f66576c = "/cgi-bin/mmpay-bin/hb/batchgetorders";
        lVar.f66577d = 5066;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiBatchGetOrders", "CgiBatchGetOrders sessionUsername:%s", str2);
    }
}
