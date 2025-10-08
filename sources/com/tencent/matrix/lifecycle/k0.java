package com.tencent.matrix.lifecycle;

import android.os.Process;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f34114d;

    public k0(Runnable runnable) {
        this.f34114d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.o.f(threadCurrentThread, "Thread.currentThread()");
        String name = threadCurrentThread.getName();
        int iMyTid = Process.myTid();
        long jCurrentTimeMillis = System.currentTimeMillis();
        vi.j.c("Matrix.Lifecycle.Thread", "thread run: tid = " + iMyTid + ", name =" + name, new Object[0]);
        this.f34114d.run();
        p pVar = q0.f34193a;
        ArrayList arrayList = q0.f34195c;
        synchronized (arrayList) {
            arrayList.add(name);
            vi.j.c("Matrix.Lifecycle.Thread", "thread(" + iMyTid + ',' + name + ") finished, alive time " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", now pool size = " + (5 - arrayList.size()), new Object[0]);
        }
    }
}
