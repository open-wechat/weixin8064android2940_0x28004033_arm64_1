package com.tencent.matrix.lifecycle;

import java.util.ArrayList;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes6.dex */
public final class l0 implements ThreadFactory {

    /* renamed from: d */
    public static final l0 f34115d = new l0();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str;
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.o.f(threadCurrentThread, "Thread.currentThread()");
        ThreadGroup threadGroup = threadCurrentThread.getThreadGroup();
        k0 k0Var = new k0(runnable);
        p pVar = q0.f34193a;
        ArrayList arrayList = q0.f34195c;
        synchronized (arrayList) {
            str = (String) ph5.h0.B(arrayList);
        }
        return new Thread(threadGroup, k0Var, str != null ? str : "matrix_x_x", 0L);
    }
}
