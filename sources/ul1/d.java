package ul1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import n60.k;
import o60.b0;
import ph5.d0;
import rg0.j1;
import wq4.b20;
import wq4.ec5;
import wq4.nh5;

/* loaded from: classes4.dex */
public final class d extends a {
    @Override // ul1.a
    public int a() {
        return 12;
    }

    @Override // ul1.a
    public int b() {
        return 15031;
    }

    @Override // ul1.a
    public String c() {
        return "MicroMsg.OpenIMContactSyncProcessor";
    }

    @Override // ul1.a
    public String d() {
        return "/cgi-bin/micromsg-bin/openimcontactsync";
    }

    @Override // ul1.a
    public boolean e() {
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("EnableSyncAfterAutoAuth", 0) == 1;
        m2.j("MicroMsg.OpenIMContactSyncProcessor", "isSyncOnAuth called EnableSyncAfterAutoAuth:" + z16, null);
        return z16;
    }

    @Override // ul1.a
    public void f(List syncItems) {
        o.g(syncItems, "syncItems");
        m2.j("MicroMsg.OpenIMContactSyncProcessor", "process() called with: syncItems = " + syncItems, null);
        ArrayList arrayList = new ArrayList(d0.q(syncItems, 10));
        Iterator it = syncItems.iterator();
        while (it.hasNext()) {
            ec5 ec5Var = (ec5) it.next();
            b20 b20Var = new b20();
            b20Var.f395256d = ec5Var.f398103d;
            nh5 nh5Var = new nh5();
            nh5Var.c(ec5Var.f398104e);
            b20Var.f395257e = nh5Var;
            arrayList.add(b20Var);
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ((k) ((b0) n0.c(b0.class))).fa((b20) it5.next());
        }
        m2.j("MicroMsg.OpenIMContactSyncProcessor", "process() end called", null);
    }
}
