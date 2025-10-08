package h71;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes8.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final CountDownLatch f259589d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f259590e;

    public q(r rVar, CountDownLatch countDownLatch) {
        this.f259590e = rVar;
        this.f259589d = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f259589d.countDown();
        r rVar = this.f259590e;
        ExecutorService executorService = rVar.f259598f;
        j71.g.p(3, "VideoProxy", "proxy server wait for request", null);
        while (!Thread.currentThread().isInterrupted()) {
            try {
                try {
                    try {
                        Socket socketAccept = rVar.f259597e.accept();
                        CountDownLatch countDownLatch = new CountDownLatch(1);
                        p pVar = new p(rVar, socketAccept, countDownLatch);
                        Future<?> futureSubmit = ((AbstractExecutorService) executorService).submit(pVar);
                        j71.n nVar = (j71.n) executorService;
                        ((ThreadPoolExecutor) executorService).setCorePoolSize(nVar.getActiveCount() + nVar.getQueue().size() + 2);
                        pVar.f259586e = futureSubmit;
                        countDownLatch.countDown();
                    } catch (IOException e16) {
                        j71.g.p(6, "VideoProxy", "proxy server is quit, reason IO:" + j71.g.h(e16, false), null);
                    } catch (OutOfMemoryError e17) {
                        j71.g.p(6, "VideoProxy", "proxy server is quit, reason OOM:" + j71.g.h(e17, false), null);
                    }
                } catch (SocketException e18) {
                    if (rVar.f259597e.isClosed()) {
                        j71.g.p(3, "VideoProxy", "proxy server is closed", null);
                    } else {
                        j71.g.p(6, "VideoProxy", "proxy server is quit, reason SOCKET:" + j71.g.h(e18, false), null);
                    }
                }
            } finally {
                j71.g.p(3, "VideoProxy", "shutdown thread pool", null);
                ((ThreadPoolExecutor) executorService).shutdownNow();
                j71.g.p(3, "VideoProxy", "proxy server stopped", null);
            }
        }
    }
}
