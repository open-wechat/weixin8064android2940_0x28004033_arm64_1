package org.chromium.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import org.chromium.base.task.PostTask;

/* loaded from: classes11.dex */
public class ThreadUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object sLock = new Object();
    private static boolean sThreadAssertsDisabledForTesting;
    private static volatile Handler sUiThreadHandler;
    private static volatile boolean sWillOverride;

    public static class ThreadChecker {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final long mThreadId = Process.myTid();

        public void assertOnValidThread() {
        }
    }

    public static void assertOnBackgroundThread() {
    }

    public static void assertOnUiThread() {
    }

    public static void checkUiThread() {
        if (!sThreadAssertsDisabledForTesting && !runningOnUiThread()) {
            throw new IllegalStateException("Must be called on the UI thread.");
        }
    }

    public static void clearUiThreadForTesting() {
        sWillOverride = false;
        PostTask.resetUiThreadForTesting();
        sUiThreadHandler = null;
    }

    public static Handler getUiThreadHandler() {
        if (sUiThreadHandler != null) {
            return sUiThreadHandler;
        }
        if (sWillOverride) {
            throw new RuntimeException("Did not yet override the UI thread");
        }
        setUiThread(Looper.getMainLooper());
        return sUiThreadHandler;
    }

    public static Looper getUiThreadLooper() {
        return getUiThreadHandler().getLooper();
    }

    private static boolean isThreadPriorityAudio(int i16) {
        return Process.getThreadPriority(i16) == -16;
    }

    public static <T> FutureTask<T> postOnUiThread(FutureTask<T> futureTask) {
        PostTask.postTask(7, futureTask);
        return futureTask;
    }

    public static void postOnUiThreadDelayed(Runnable runnable, long j16) {
        PostTask.postDelayedTask(7, runnable, j16);
    }

    public static <T> FutureTask<T> runOnUiThread(FutureTask<T> futureTask) {
        PostTask.runOrPostTask(7, futureTask);
        return futureTask;
    }

    public static void runOnUiThreadBlocking(Runnable runnable) {
        PostTask.runSynchronously(7, runnable);
    }

    public static <T> T runOnUiThreadBlockingNoException(Callable<T> callable) {
        try {
            return (T) runOnUiThreadBlocking(callable);
        } catch (ExecutionException e16) {
            throw new RuntimeException("Error occurred waiting for callable", e16);
        }
    }

    public static boolean runningOnUiThread() {
        return getUiThreadHandler().getLooper() == Looper.myLooper();
    }

    public static void setThreadAssertsDisabledForTesting(boolean z16) {
        sThreadAssertsDisabledForTesting = z16;
        ResettersForTesting.register(new ThreadUtils$$a());
    }

    public static void setThreadPriorityAudio(int i16) throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(i16, -16);
    }

    public static void setUiThread(Looper looper) {
        synchronized (sLock) {
            if (sUiThreadHandler == null) {
                Handler handler = new Handler(looper);
                PostTask.onUiThreadReady(handler);
                sUiThreadHandler = handler;
                TraceEvent.onUiThreadReady();
            } else if (sUiThreadHandler.getLooper() != looper) {
                throw new RuntimeException("UI thread looper is already set to " + sUiThreadHandler.getLooper() + " (Main thread looper is " + Looper.getMainLooper() + "), cannot set to new looper " + looper);
            }
        }
    }

    public static void setWillOverrideUiThread() {
        sWillOverride = true;
    }

    public static void postOnUiThread(Runnable runnable) {
        PostTask.postTask(7, runnable);
    }

    public static <T> FutureTask<T> runOnUiThread(Callable<T> callable) {
        return runOnUiThread(new FutureTask(callable));
    }

    public static <T> T runOnUiThreadBlocking(Callable<T> callable) {
        return (T) PostTask.runSynchronously(7, callable);
    }

    public static void runOnUiThread(Runnable runnable) {
        PostTask.runOrPostTask(7, runnable);
    }
}
