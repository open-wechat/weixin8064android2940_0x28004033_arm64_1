package kotlinx.coroutines;

import java.lang.Thread;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes11.dex */
public abstract class s0 {

    /* renamed from: a */
    public static final List f293226a = vk5.d0.v(vk5.v.a(r0.a()));

    public static final void a(th5.l lVar, Throwable th6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Throwable runtimeException;
        Iterator it = f293226a.iterator();
        while (it.hasNext()) {
            try {
                ((q0) it.next()).handleException(lVar, th6);
            } catch (Throwable th7) {
                Thread threadCurrentThread = Thread.currentThread();
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
                if (th6 == th7) {
                    runtimeException = th6;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th7);
                    oh5.a.a(runtimeException, th6);
                }
                uncaughtExceptionHandler.uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            Result.Companion companion = Result.INSTANCE;
            oh5.a.a(th6, new k1(lVar));
            Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th8) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th8));
        }
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th6);
    }
}
