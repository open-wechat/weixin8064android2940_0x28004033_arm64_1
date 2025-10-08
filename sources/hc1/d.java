package hc1;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f260506d;

    public d(CountDownLatch countDownLatch) {
        this.f260506d = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f260506d.countDown();
    }
}
