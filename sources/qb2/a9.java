package qb2;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.al2;
import wq4.b66;
import x52.nl;

/* loaded from: classes13.dex */
public final class a9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p9 f334159d;

    public a9(p9 p9Var) {
        this.f334159d = p9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xd2.q qVar;
        xd2.q qVar2;
        p9 p9Var = this.f334159d;
        if (p9Var.f334792g == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "doPollingRequestRunnable liveContext is null, cancel:".concat(p9Var.c()), null);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        LinkedList<x8> linkedList = new LinkedList();
        Iterator it = p9Var.f334786a.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        StringBuilder sb6 = new StringBuilder();
        while (it.hasNext()) {
            x8 x8Var = (x8) it.next();
            if (x8Var.f335118h > (((Number) ((o32.g) ((oh5.n) nl.f420574v3).getValue()).p()).intValue() * 1000) + jUptimeMillis) {
                break;
            }
            if (!x8Var.f335116f) {
                linkedList.add(x8Var);
                sb6.append(x8Var.toString());
                sb6.append(",");
                it.remove();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "doPollingRequest mergeGap:" + ((Number) ((o32.g) ((oh5.n) nl.f420574v3).getValue()).p()).intValue() + ", " + ((Object) sb6) + ' ' + p9Var.c(), null);
        tb2.e eVar = p9Var.f334792g;
        if (eVar != null) {
            Map map = p9Var.f334787b;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (x8 x8Var2 : linkedList) {
                arrayList.add(new oh5.l(Integer.valueOf(x8Var2.f335114d), x8Var2));
            }
            ph5.c1.m(map, arrayList);
            boolean z16 = k12.b.f285577e.u1().getInteger(4) == 3;
            al2 al2Var = new al2();
            xd2.n nVar = nc.D;
            al2Var.set(7, Integer.valueOf((nVar == null || (qVar2 = nVar.f422707c) == null) ? 0 : qVar2.f422755k));
            xd2.n nVar2 = nc.D;
            al2Var.set(5, Integer.valueOf((nVar2 == null || (qVar = nVar2.f422707c) == null) ? 0 : qVar.f422755k));
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            for (x8 x8Var3 : linkedList) {
                b66 b66Var = new b66();
                b66Var.set(0, Integer.valueOf(x8Var3.f335114d));
                b66Var.set(1, com.tencent.mm.protobuf.g.b(x8Var3.f335115e.toByteArray()));
                b66Var.set(2, (com.tencent.mm.protobuf.g) ((ConcurrentHashMap) p9Var.f334788c).get(Integer.valueOf(x8Var3.f335114d)));
                arrayList2.add(b66Var);
            }
            LinkedList linkedList2 = new LinkedList(arrayList2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "doPollingRequestRunnable request, cmdId to lastBuffer:".concat(ph5.n0.e0(linkedList2, null, null, null, 0, null, z8.f335192d, 31, null)), null);
            rb2.c2 c2Var = new rb2.c2(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, ((zd2.x0) eVar.a(zd2.x0.class)).f444321u, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n, z16 ? np2.c.f(al2Var) : null, com.tencent.mm.protobuf.g.b(((zd2.x0) eVar.a(zd2.x0.class)).f444314n), linkedList2, ((zd2.v0) eVar.a(zd2.v0.class)).f444126b5, p9Var, al2Var);
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                ((x8) it5.next()).f335119i = c2Var;
            }
            c2Var.j();
        }
        p9.b(p9Var);
    }
}
