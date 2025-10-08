package pl5;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f328611d;

    public s(t tVar) {
        this.f328611d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        long j16;
        while (true) {
            t tVar = this.f328611d;
            long jNanoTime = System.nanoTime();
            synchronized (tVar) {
                Iterator it = ((ArrayDeque) tVar.f328617d).iterator();
                sl5.d dVar = null;
                long j17 = Long.MIN_VALUE;
                int i16 = 0;
                int i17 = 0;
                while (it.hasNext()) {
                    sl5.d dVar2 = (sl5.d) it.next();
                    if (tVar.a(dVar2, jNanoTime) > 0) {
                        i17++;
                    } else {
                        i16++;
                        long j18 = jNanoTime - dVar2.f357288o;
                        if (j18 > j17) {
                            dVar = dVar2;
                            j17 = j18;
                        }
                    }
                }
                j16 = tVar.f328615b;
                if (j17 >= j16 || i16 > tVar.f328614a) {
                    ((ArrayDeque) tVar.f328617d).remove(dVar);
                    ql5.e.d(dVar.f357278e);
                    j16 = 0;
                } else if (i16 > 0) {
                    j16 -= j17;
                } else if (i17 <= 0) {
                    tVar.f328619f = false;
                    j16 = -1;
                }
            }
            if (j16 == -1) {
                return;
            }
            if (j16 > 0) {
                long j19 = j16 / 1000000;
                long j26 = j16 - (1000000 * j19);
                synchronized (this.f328611d) {
                    try {
                        this.f328611d.wait(j19, (int) j26);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }
}
