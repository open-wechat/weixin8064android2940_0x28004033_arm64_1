package xe4;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.x10;
import wq4.y10;

/* loaded from: classes2.dex */
public class a extends com.tencent.mm.modelbase.i {
    public a() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new x10();
        lVar.f66575b = new y10();
        lVar.f66577d = 2913;
        lVar.f66576c = "/cgi-bin/mmpay-bin/closeunipayorder";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiCloseUniPayOrder", "close uni pay order", null);
    }
}
