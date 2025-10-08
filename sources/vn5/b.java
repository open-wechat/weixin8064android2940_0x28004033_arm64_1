package vn5;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f385101d;

    public b(c cVar) {
        this.f385101d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f385101d;
        ConcurrentLinkedQueue concurrentLinkedQueue = cVar.f385106c;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (fVar.f385120o > jNanoTime) {
                return;
            }
            if (concurrentLinkedQueue.remove(fVar)) {
                cVar.f385107d.e(fVar);
            }
        }
    }
}
