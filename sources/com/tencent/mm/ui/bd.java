package com.tencent.mm.ui;

import android.os.Looper;
import java.lang.reflect.Field;

/* loaded from: classes9.dex */
public final class bd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f186287d;

    public bd(Runnable runnable) {
        this.f186287d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException {
        dd ddVar = kd.f195872c;
        Looper looperMyLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        boolean zB = kotlin.jvm.internal.o.b(looperMyLooper, mainLooper);
        Runnable runnable = this.f186287d;
        if (zB) {
            runnable.run();
            return;
        }
        Field field = kd.f195874e;
        kotlin.jvm.internal.o.d(field);
        Object obj = field.get(null);
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.lang.ThreadLocal<in android.os.Looper>");
        ThreadLocal threadLocal = (ThreadLocal) obj;
        try {
            threadLocal.set(mainLooper);
            runnable.run();
        } finally {
            threadLocal.set(looperMyLooper);
        }
    }
}
