package ul1;

import com.tencent.mm.booter.w1;
import com.tencent.mm.plugin.zero.b1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dv0.w;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import rg0.j1;
import wq4.b20;
import wq4.ec5;
import wq4.nh5;

/* loaded from: classes4.dex */
public final class c extends a {

    /* renamed from: a */
    public final w f373979a = new b();

    @Override // ul1.a
    public int a() {
        return 11;
    }

    @Override // ul1.a
    public int b() {
        return 8674;
    }

    @Override // ul1.a
    public String c() {
        return "MicroMsg.ContactSyncProcessor";
    }

    @Override // ul1.a
    public String d() {
        return "/cgi-bin/micromsg-bin/contactsync";
    }

    @Override // ul1.a
    public boolean e() {
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("EnableSyncAfterAutoAuth", 0) == 1;
        m2.j("MicroMsg.ContactSyncProcessor", "isSyncOnAuth called EnableSyncAfterAutoAuth:" + z16, null);
        return z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Throwable] */
    @Override // ul1.a
    public void f(List syncItems) {
        o.g(syncItems, "syncItems");
        Object[] objArr = null;
        m2.j("MicroMsg.ContactSyncProcessor", "process() called with: syncItems = " + Integer.valueOf(syncItems.size()), null);
        if (syncItems.isEmpty()) {
            return;
        }
        b1 b1Var = new b1();
        w wVar = this.f373979a;
        b1Var.b(wVar);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int size = syncItems.size();
        Iterator it = syncItems.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ?? r46 = objArr;
                c0.p();
                throw r46;
            }
            ec5 ec5Var = (ec5) next;
            b20 b20Var = new b20();
            b20Var.f395256d = ec5Var.f398103d;
            nh5 nh5Var = new nh5();
            nh5Var.c(ec5Var.f398104e);
            b20Var.f395257e = nh5Var;
            Iterator it5 = it;
            int i18 = size;
            m2.j("MicroMsg.ContactSyncProcessor", "process cmd ret:" + b1Var.d(wVar, i16, size, b20Var, false, w1.e(), 5) + " diff:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " index:" + i16 + " size:" + i18, null);
            size = i18;
            objArr = null;
            i16 = i17;
            it = it5;
        }
        b1Var.a(wVar);
        m2.j("MicroMsg.ContactSyncProcessor", "process() end called", objArr);
    }
}
