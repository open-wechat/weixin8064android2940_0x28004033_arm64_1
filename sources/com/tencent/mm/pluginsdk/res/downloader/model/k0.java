package com.tencent.mm.pluginsdk.res.downloader.model;

import android.os.Looper;
import android.os.Process;

/* loaded from: classes8.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f179381d;

    public k0(Runnable runnable, i0 i0Var) {
        this.f179381d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        if (!(Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) && Process.getThreadPriority(Process.myTid()) != 10) {
            Process.setThreadPriority(10);
        }
        Runnable runnable = this.f179381d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
