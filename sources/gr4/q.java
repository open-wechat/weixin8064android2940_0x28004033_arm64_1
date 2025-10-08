package gr4;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes11.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CountDownLatch f255528d;

    public q(t tVar, CountDownLatch countDownLatch) {
        this.f255528d = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f255528d.countDown();
    }
}
