package l;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final c f294775d;

    public b(c cVar, CountDownLatch countDownLatch) {
        this.f294775d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f294775d.f294776d.run();
        } catch (Exception e16) {
            g.b.c("exception: %s", e16);
        }
    }
}
