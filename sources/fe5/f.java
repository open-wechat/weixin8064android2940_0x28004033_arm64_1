package fe5;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import ki5.v;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class f implements a {

    /* renamed from: f */
    public static final oh5.g f228429f;

    /* renamed from: g */
    public static final oh5.g f228430g;

    /* renamed from: h */
    public static final Map f228431h;

    /* renamed from: d */
    public static final /* synthetic */ v[] f228427d = {i0.e(new a0(i0.a(f.class), "stubExecutor", "getStubExecutor()Ljava/util/concurrent/ScheduledExecutorService;")), i0.e(new a0(i0.a(f.class), "stubHandlerThreads", "getStubHandlerThreads()Ljava/util/List;"))};

    /* renamed from: i */
    public static final f f228432i = new f();

    /* renamed from: e */
    public static final Handler f228428e = new Handler(Looper.getMainLooper());

    static {
        oh5.i iVar = oh5.i.f319903d;
        f228429f = oh5.h.b(iVar, d.f228425d);
        f228430g = oh5.h.b(iVar, e.f228426d);
        f228431h = new LinkedHashMap();
    }

    @Override // fe5.a
    public Future a(Runnable runnable) {
        o.h(runnable, "runnable");
        FutureTask futureTask = new FutureTask(runnable, null);
        f228428e.post(futureTask);
        return new i(futureTask);
    }

    @Override // fe5.a
    public Future b(Runnable runnable, String str) {
        Handler handler;
        o.h(runnable, "runnable");
        if (str == null) {
            return execute(runnable);
        }
        f fVar = f228432i;
        FutureTask futureTask = new FutureTask(runnable, null);
        fVar.getClass();
        Map map = f228431h;
        synchronized (map) {
            handler = (Handler) ((LinkedHashMap) map).get(str);
            if (handler == null) {
                oh5.g gVar = f228430g;
                v vVar = f228427d[1];
                List list = (List) gVar.getValue();
                int iHashCode = str.hashCode();
                if (iHashCode < 0) {
                    iHashCode *= -1;
                }
                HandlerThread handlerThread = (HandlerThread) list.get(iHashCode % 50);
                if (!handlerThread.isAlive()) {
                    handlerThread.start();
                    handlerThread.getName();
                }
                Handler handler2 = new Handler(handlerThread.getLooper());
                handlerThread.getName();
                map.put(str, handler2);
                handler = handler2;
            }
        }
        handler.postDelayed(futureTask, 0L);
        return futureTask;
    }

    @Override // fe5.a
    public Future c(Runnable runnable, long j16) {
        o.h(runnable, "runnable");
        oh5.g gVar = f228429f;
        v vVar = f228427d[0];
        ScheduledFuture<?> scheduledFutureSchedule = ((ScheduledExecutorService) gVar.getValue()).schedule(runnable, j16, TimeUnit.MILLISECONDS);
        o.c(scheduledFutureSchedule, "stubExecutor.schedule(ru\u2026s, TimeUnit.MILLISECONDS)");
        return scheduledFutureSchedule;
    }

    @Override // fe5.a
    public Future execute(Runnable runnable) {
        o.h(runnable, "runnable");
        FutureTask futureTask = new FutureTask(runnable, null);
        oh5.g gVar = f228429f;
        v vVar = f228427d[0];
        ((ScheduledExecutorService) gVar.getValue()).execute(futureTask);
        return futureTask;
    }
}
