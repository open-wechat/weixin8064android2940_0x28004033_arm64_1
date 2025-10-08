package xe4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.tf6;
import wq4.uf6;

/* loaded from: classes2.dex */
public class d extends com.tencent.mm.modelbase.i {
    public d(LinkedList linkedList) {
        tf6 tf6Var = new tf6();
        tf6Var.f410736d = linkedList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = tf6Var;
        lVar.f66575b = new uf6();
        lVar.f66577d = 2638;
        lVar.f66576c = "/cgi-bin/mmpay-bin/updateunipayorder";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiUpdateUniPayOrder", "update uni pay order", null);
    }
}
