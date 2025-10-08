package gr4;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CountDownLatch f255526d;

    /* renamed from: e */
    public final /* synthetic */ t f255527e;

    public p(t tVar, CountDownLatch countDownLatch) {
        this.f255527e = tVar;
        this.f255526d = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        CountDownLatch countDownLatch = this.f255526d;
        if (countDownLatch.getCount() > 0) {
            try {
                countDownLatch.await(20000L, TimeUnit.MILLISECONDS);
            } catch (Throwable unused) {
            }
        }
        this.f255527e.f255536d.f181731h.post(new o(this));
    }
}
