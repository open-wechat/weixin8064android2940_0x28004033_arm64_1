package tn;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import rd5.t0;
import rd5.u0;

/* loaded from: classes11.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final p f365959d = new p();

    @Override // java.lang.Runnable
    public final void run() throws ExecutionException, InterruptedException, TimeoutException {
        u0 u0Var = t0.f344539d;
        FutureTask futureTask = q.f365963d;
        if (futureTask == null) {
            kotlin.jvm.internal.o.o("futureTask");
            throw null;
        }
        ((t0) u0Var).g(futureTask);
        try {
            FutureTask futureTask2 = q.f365963d;
            if (futureTask2 != null) {
                futureTask2.get(10L, TimeUnit.SECONDS);
            } else {
                kotlin.jvm.internal.o.o("futureTask");
                throw null;
            }
        } catch (TimeoutException unused) {
            m2.e("MicroMsg.PluginCamera", "futureTask TimeoutException cancel", null);
            FutureTask futureTask3 = q.f365963d;
            if (futureTask3 == null) {
                kotlin.jvm.internal.o.o("futureTask");
                throw null;
            }
            if (futureTask3.isCancelled()) {
                return;
            }
            FutureTask futureTask4 = q.f365963d;
            if (futureTask4 == null) {
                kotlin.jvm.internal.o.o("futureTask");
                throw null;
            }
            if (futureTask4.isDone()) {
                return;
            }
            FutureTask futureTask5 = q.f365963d;
            if (futureTask5 != null) {
                futureTask5.cancel(true);
            } else {
                kotlin.jvm.internal.o.o("futureTask");
                throw null;
            }
        } catch (Exception unused2) {
            m2.e("MicroMsg.PluginCamera", "futureTask Exception", null);
        }
    }
}
