package com.tencent.mm.ipcinvoker;

import java.lang.Thread;

/* loaded from: classes11.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f64377d;

    public n0(o0 o0Var, Runnable runnable) {
        this.f64377d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            r0 r0Var = r0.f64395b;
            this.f64377d.run();
        } catch (Throwable th6) {
            try {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = Thread.currentThread().getUncaughtExceptionHandler();
                if (uncaughtExceptionHandler == null) {
                    uncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                }
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th6);
                }
                throw th6;
            } catch (Throwable th7) {
                r0 r0Var2 = r0.f64395b;
                throw th7;
            }
        }
    }
}
