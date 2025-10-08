package ln0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.o;
import rd5.t0;
import rd5.u0;

/* loaded from: classes11.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final f f298823d = new f();

    @Override // java.lang.Runnable
    public final void run() throws ExecutionException, InterruptedException, TimeoutException {
        u0 u0Var = t0.f344539d;
        FutureTask futureTask = g.f298824a;
        if (futureTask == null) {
            o.o("futureTask");
            throw null;
        }
        ((t0) u0Var).g(futureTask);
        try {
            FutureTask futureTask2 = g.f298824a;
            if (futureTask2 != null) {
                futureTask2.get(10L, TimeUnit.SECONDS);
            } else {
                o.o("futureTask");
                throw null;
            }
        } catch (TimeoutException unused) {
            m2.e("MicroMsg.CameraReportHelper", "futureTask TimeoutException cancel", null);
            FutureTask futureTask3 = g.f298824a;
            if (futureTask3 == null) {
                o.o("futureTask");
                throw null;
            }
            if (futureTask3.isCancelled()) {
                return;
            }
            FutureTask futureTask4 = g.f298824a;
            if (futureTask4 == null) {
                o.o("futureTask");
                throw null;
            }
            if (futureTask4.isDone()) {
                return;
            }
            FutureTask futureTask5 = g.f298824a;
            if (futureTask5 != null) {
                futureTask5.cancel(true);
            } else {
                o.o("futureTask");
                throw null;
            }
        } catch (Exception unused2) {
            m2.e("MicroMsg.CameraReportHelper", "futureTask Exception", null);
        }
    }
}
