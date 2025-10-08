package s72;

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
public final class j6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x6 f353044d;

    public j6(x6 x6Var) {
        this.f353044d = x6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x6 x6Var = this.f353044d;
        if (x6Var.f353486g) {
            return;
        }
        if (x6Var.f353487h == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "doPollingRequestRunnable liveContext is null, cancel:".concat(x6Var.c()), null);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        LinkedList<f6> linkedList = new LinkedList();
        Iterator it = x6Var.f353480a.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        StringBuilder sb6 = new StringBuilder();
        while (it.hasNext()) {
            f6 f6Var = (f6) it.next();
            if (f6Var.f352958h > (((Number) ((o32.g) ((oh5.n) nl.f420574v3).getValue()).p()).intValue() * 1000) + jUptimeMillis) {
                break;
            }
            if (!f6Var.f352956f) {
                linkedList.add(f6Var);
                sb6.append(f6Var.toString());
                sb6.append(",");
                it.remove();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "doPollingRequest mergeGap:" + ((Number) ((o32.g) ((oh5.n) nl.f420574v3).getValue()).p()).intValue() + ", " + ((Object) sb6) + ' ' + x6Var.c(), null);
        h6 h6Var = x6Var.f353487h;
        if (h6Var != null) {
            Map map = x6Var.f353481b;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (f6 f6Var2 : linkedList) {
                arrayList.add(new oh5.l(Integer.valueOf(f6Var2.f352954d), f6Var2));
            }
            ph5.c1.m(map, arrayList);
            boolean z16 = k12.b.f285577e.u1().getInteger(4) == 3;
            al2 al2Var = new al2();
            al2Var.set(7, 0);
            al2Var.set(5, 0);
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            for (f6 f6Var3 : linkedList) {
                b66 b66Var = new b66();
                b66Var.set(0, Integer.valueOf(f6Var3.f352954d));
                b66Var.set(1, com.tencent.mm.protobuf.g.b(f6Var3.f352955e.toByteArray()));
                b66Var.set(2, (com.tencent.mm.protobuf.g) ((ConcurrentHashMap) x6Var.f353482c).get(Integer.valueOf(f6Var3.f352954d)));
                arrayList2.add(b66Var);
            }
            LinkedList linkedList2 = new LinkedList(arrayList2);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "doPollingRequestRunnable request, cmdId to lastBuffer:".concat(ph5.n0.e0(linkedList2, null, null, null, 0, null, i6.f353016d, 31, null)), null);
            if (x6Var.f353486g) {
                return;
            }
            long j16 = h6Var.f352996a;
            long j17 = h6Var.f352997b;
            String str = h6Var.f352998c;
            String str2 = h6Var.f352999d;
            String strF = z16 ? np2.c.f(al2Var) : null;
            di5.a aVar = h6Var.f353000e;
            rb2.c2 c2Var = new rb2.c2(j16, j17, str, str2, strF, com.tencent.mm.protobuf.g.b(aVar != null ? (byte[]) aVar.invoke() : null), linkedList2, null, x6Var, al2Var);
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                ((f6) it5.next()).f352959i = c2Var;
            }
            c2Var.j();
        }
        x6.b(x6Var);
    }
}
