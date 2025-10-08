package j71;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class n extends ThreadPoolExecutor {

    /* renamed from: d, reason: collision with root package name */
    public final String f278087d;

    public n(String str) {
        super(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        this.f278087d = "";
        this.f278087d = str;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th6) throws ExecutionException, InterruptedException {
        super.afterExecute(runnable, th6);
        if (th6 == null && (runnable instanceof Future)) {
            try {
                Future future = (Future) runnable;
                if (future.isDone() && !future.isCancelled()) {
                    g.p(3, "ThreadUtils", "before future.get()", null);
                    future.get();
                    g.p(3, "ThreadUtils", "after future.get()", null);
                }
            } catch (InterruptedException unused) {
                g.p(5, "ThreadUtils", "InterruptedException", null);
                Thread.currentThread().interrupt();
            } catch (CancellationException e16) {
                th6 = e16;
                g.p(5, "ThreadUtils", "CancellationException", null);
            } catch (ExecutionException e17) {
                g.p(5, "ThreadUtils", "ExecutionException", null);
                th6 = e17.getCause();
            }
        }
        if (th6 != null) {
            g.p(6, "ThreadUtils", this.f278087d + " error occurred during processing request:" + g.h(th6, false), null);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        g.p(4, "ThreadUtils", "beforeExecute: thread=" + thread.toString() + " thread.state=" + thread.getState() + " runnable=" + runnable.toString(), null);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return super.newTaskFor(runnable, obj);
    }

    public n(int i16, int i17, long j16, TimeUnit timeUnit, BlockingQueue blockingQueue) {
        super(i16, i17, j16, timeUnit, blockingQueue);
        this.f278087d = "";
    }
}
