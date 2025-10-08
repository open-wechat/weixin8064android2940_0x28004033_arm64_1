package bm5;

/* loaded from: classes14.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final g a() throws InterruptedException {
        g gVar = g.f17047j;
        kotlin.jvm.internal.o.d(gVar);
        g gVar2 = gVar.f17050f;
        if (gVar2 == null) {
            long jNanoTime = System.nanoTime();
            g.class.wait(g.f17045h);
            g gVar3 = g.f17047j;
            kotlin.jvm.internal.o.d(gVar3);
            if (gVar3.f17050f != null || System.nanoTime() - jNanoTime < g.f17046i) {
                return null;
            }
            return g.f17047j;
        }
        long jNanoTime2 = gVar2.f17051g - System.nanoTime();
        if (jNanoTime2 > 0) {
            long j16 = jNanoTime2 / 1000000;
            g.class.wait(j16, (int) (jNanoTime2 - (1000000 * j16)));
            return null;
        }
        g gVar4 = g.f17047j;
        kotlin.jvm.internal.o.d(gVar4);
        gVar4.f17050f = gVar2.f17050f;
        gVar2.f17050f = null;
        return gVar2;
    }
}
