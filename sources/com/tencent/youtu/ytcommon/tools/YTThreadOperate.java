package com.tencent.youtu.ytcommon.tools;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* loaded from: classes14.dex */
public class YTThreadOperate {
    private static Handler mHandler = new Handler(Looper.getMainLooper());
    private static ExecutorService mExecutorService = Executors.newFixedThreadPool(3);

    public interface UiThreadCallback<T> {
        void callback(T t16);
    }

    public static void runOnSubThread(final Runnable runnable) {
        mExecutorService.submit(new Runnable() { // from class: com.tencent.youtu.ytcommon.tools.YTThreadOperate.1
            @Override // java.lang.Runnable
            public void run() {
                runnable.run();
            }
        });
    }

    public static void runOnUiThread(Runnable runnable) {
        mHandler.post(runnable);
    }

    public static void runOnUiThreadDelay(Runnable runnable, long j16) {
        mHandler.postDelayed(runnable, j16);
    }

    public static <T> Future<T> runOnSubThread(final Callable<T> callable) {
        return mExecutorService.submit(new Callable<T>() { // from class: com.tencent.youtu.ytcommon.tools.YTThreadOperate.2
            @Override // java.util.concurrent.Callable
            public T call() {
                try {
                    return (T) callable.call();
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static <T> void runOnSubThread(final Callable<T> callable, final UiThreadCallback<T> uiThreadCallback) {
        mExecutorService.submit(new Runnable() { // from class: com.tencent.youtu.ytcommon.tools.YTThreadOperate.3
            @Override // java.lang.Runnable
            public void run() throws Exception {
                final Object objCall;
                try {
                    objCall = callable.call();
                } catch (Exception unused) {
                    objCall = null;
                }
                YTThreadOperate.mHandler.post(new Runnable() { // from class: com.tencent.youtu.ytcommon.tools.YTThreadOperate.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        UiThreadCallback uiThreadCallback2 = uiThreadCallback;
                        if (uiThreadCallback2 != null) {
                            try {
                                uiThreadCallback2.callback(objCall);
                            } catch (Exception e16) {
                                YTException.report(e16);
                            }
                        }
                    }
                });
            }
        });
    }
}
