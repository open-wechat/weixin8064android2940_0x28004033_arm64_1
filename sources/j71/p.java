package j71;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes8.dex */
public abstract class p {
    public static Object a(Callable callable, int i16, boolean z16, String str, String str2) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(callable);
        executorServiceNewSingleThreadExecutor.shutdown();
        String str3 = "job " + str + " ";
        try {
            return futureSubmit.get(i16, TimeUnit.MILLISECONDS);
        } catch (TimeoutException unused) {
            if (z16) {
                g.p(4, str2, str3 + "cancelled", null);
                futureSubmit.cancel(true);
            }
            return null;
        }
    }

    public static Future b(Runnable runnable, String str) {
        n nVar = new n("job " + str + " ");
        Future<?> futureSubmit = nVar.submit(runnable);
        nVar.shutdown();
        return futureSubmit;
    }
}
