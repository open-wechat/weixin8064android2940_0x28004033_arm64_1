package org.chromium.base;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.lang.Thread;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.build.annotations.MainDex;

@JNINamespace("base::android")
@MainDex
/* loaded from: classes14.dex */
public class JavaHandlerThread {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final HandlerThread mThread;
    private Throwable mUnhandledException;

    /* renamed from: org.chromium.base.JavaHandlerThread$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ long val$nativeEvent;
        final /* synthetic */ long val$nativeThread;

        public AnonymousClass1(long j16, long j17) {
            j = j16;
            j = j17;
        }

        @Override // java.lang.Runnable
        public void run() {
            JavaHandlerThreadJni.get().initializeThread(j, j);
        }
    }

    /* renamed from: org.chromium.base.JavaHandlerThread$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ long val$nativeThread;

        public AnonymousClass2(long j16) {
            j = j16;
        }

        @Override // java.lang.Runnable
        public void run() {
            JavaHandlerThread.this.mThread.quit();
            JavaHandlerThreadJni.get().onLooperStopped(j);
        }
    }

    /* renamed from: org.chromium.base.JavaHandlerThread$3 */
    public class AnonymousClass3 implements Thread.UncaughtExceptionHandler {
        public AnonymousClass3() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th6) {
            JavaHandlerThread.this.mUnhandledException = th6;
        }
    }

    public interface Natives {
        void initializeThread(long j16, long j17);

        void onLooperStopped(long j16);
    }

    public JavaHandlerThread(String str, int i16) {
        this.mThread = new HandlerThread(str, i16);
    }

    private static JavaHandlerThread create(String str, int i16) {
        return new JavaHandlerThread(str, i16);
    }

    private Throwable getUncaughtExceptionIfAny() {
        return this.mUnhandledException;
    }

    private boolean hasStarted() {
        return this.mThread.getState() != Thread.State.NEW;
    }

    private boolean isAlive() {
        return this.mThread.isAlive();
    }

    private void joinThread() throws InterruptedException {
        boolean z16 = false;
        while (!z16) {
            try {
                this.mThread.join();
                z16 = true;
            } catch (InterruptedException unused) {
            }
        }
    }

    private void listenForUncaughtExceptionsForTesting() {
        this.mThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: org.chromium.base.JavaHandlerThread.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th6) {
                JavaHandlerThread.this.mUnhandledException = th6;
            }
        });
    }

    private void quitThreadSafely(long j16) {
        new Handler(this.mThread.getLooper()).post(new Runnable() { // from class: org.chromium.base.JavaHandlerThread.2
            final /* synthetic */ long val$nativeThread;

            public AnonymousClass2(long j162) {
                j = j162;
            }

            @Override // java.lang.Runnable
            public void run() {
                JavaHandlerThread.this.mThread.quit();
                JavaHandlerThreadJni.get().onLooperStopped(j);
            }
        });
        this.mThread.getLooper().quitSafely();
    }

    private void startAndInitialize(long j16, long j17) {
        maybeStart();
        new Handler(this.mThread.getLooper()).post(new Runnable() { // from class: org.chromium.base.JavaHandlerThread.1
            final /* synthetic */ long val$nativeEvent;
            final /* synthetic */ long val$nativeThread;

            public AnonymousClass1(long j162, long j172) {
                j = j162;
                j = j172;
            }

            @Override // java.lang.Runnable
            public void run() {
                JavaHandlerThreadJni.get().initializeThread(j, j);
            }
        });
    }

    public Looper getLooper() {
        return this.mThread.getLooper();
    }

    public void maybeStart() {
        if (hasStarted()) {
            return;
        }
        this.mThread.start();
    }
}
