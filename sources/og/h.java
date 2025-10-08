package og;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final FutureTask f319444d;

    public h(Runnable runnable) {
        this.f319444d = new FutureTask(runnable, 0);
    }

    public boolean a(long j16) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            this.f319444d.get(j16, TimeUnit.MILLISECONDS);
            return true;
        } catch (InterruptedException e16) {
            hg.i.c("MagicBrush.SyncTask", e16, "await failed", new Object[0]);
            return false;
        } catch (ExecutionException e17) {
            hg.i.c("MagicBrush.SyncTask", e17, "execute failed", new Object[0]);
            return false;
        } catch (TimeoutException e18) {
            hg.i.c("MagicBrush.SyncTask", e18, "execute timeout", new Object[0]);
            return false;
        }
    }

    public Object b() {
        try {
            return this.f319444d.get();
        } catch (InterruptedException e16) {
            hg.i.c("MagicBrush.SyncTask", e16, "await failed", new Object[0]);
            return null;
        } catch (ExecutionException e17) {
            hg.i.c("MagicBrush.SyncTask", e17, "execute failed", new Object[0]);
            return null;
        }
    }

    public void onDestroy() {
        run();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f319444d.run();
    }

    public h(Callable callable) {
        this.f319444d = new FutureTask(callable);
    }
}
