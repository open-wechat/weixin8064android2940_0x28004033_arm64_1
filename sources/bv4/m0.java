package bv4;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public enum m0 implements ForkJoinPool.ForkJoinWorkerThreadFactory {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final Field f18396d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f18397e = new AtomicInteger(0);

    m0() {
        Field declaredField;
        try {
            declaredField = Looper.class.getDeclaredField("sThreadLocal");
            declaredField.setAccessible(true);
        } catch (Throwable th6) {
            m2.n("MicroMsg.ServiceManager", th6, "Fail to get Looper TLS field.", new Object[0]);
            declaredField = null;
        }
        this.f18396d = declaredField;
    }

    @Override // java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory
    public ForkJoinWorkerThread newThread(ForkJoinPool forkJoinPool) {
        int andIncrement = this.f18397e.getAndIncrement();
        l0 l0Var = new l0(this, forkJoinPool, forkJoinPool);
        l0Var.setName("wc_srvinit_" + andIncrement);
        l0Var.setPriority(6);
        return l0Var;
    }
}
