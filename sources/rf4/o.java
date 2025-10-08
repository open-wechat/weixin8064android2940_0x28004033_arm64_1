package rf4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class o extends com.tencent.mm.wallet_core.model.h1 {
    public o(String str, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        wq4.b bVar = new wq4.b();
        bVar.f395194e = str;
        bVar.f395193d = linkedList;
        lVar.f66574a = bVar;
        lVar.f66575b = new wq4.c();
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaabatchqueryorderinfo";
        lVar.f66577d = 5019;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiAABatchQueryOrderInfo", "CgiAABatchQueryOrderInfo groupId:%s", str);
    }
}
