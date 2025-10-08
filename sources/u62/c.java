package u62;

import ah0.z;
import kotlin.jvm.internal.o;
import qb2.nc;
import r62.v;
import wq4.g21;
import wq4.jp1;
import zd2.x0;

/* loaded from: classes3.dex */
public final class c implements v {
    @Override // r62.v
    public boolean a(r62.c cgiResp) {
        jp1 jp1Var;
        g21 g21Var;
        o.g(cgiResp, "cgiResp");
        int i16 = cgiResp.f342817a;
        int i17 = cgiResp.f342818b;
        r62.b bVar = cgiResp.f342819c;
        jp1 jp1Var2 = (bVar == null || (g21Var = bVar.f342815a) == null) ? null : (jp1) g21Var.getCustom(3);
        np2.b bVar2 = np2.b.f313277b;
        z.a(bVar2, "liveHeartBeatSvrErr", (jp1Var2 != null ? jp1Var2.getLong(0) : 0L) != 0, null, null, false, false, new a(i16, i17), 60, null);
        x0 x0Var = (x0) nc.f334681a.i(x0.class);
        z.a(bVar2, "liveHeartBeatLocalErr", ((x0Var == null || (jp1Var = x0Var.f444317q) == null) ? 0L : jp1Var.getLong(0)) != 0, null, null, false, false, new b(i16, i17, jp1Var2), 60, null);
        return true;
    }
}
