package org.chromium.base.task;

import android.os.Handler;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.chromium.base.Log;
import org.chromium.base.ResettersForTesting;
import org.chromium.base.ThreadUtils;
import org.chromium.base.annotations.JNINamespace;

@JNINamespace(LiteAppCenter.FRAMEWORK_TYPE_BASE)
/* loaded from: classes11.dex */
public class PostTask {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "PostTask";
    private static volatile boolean sNativeInitialized;
    private static volatile Executor sPrenativeThreadPoolExecutorForTesting;
    static int sTestIterationForTesting;
    private static UiThreadTaskExecutor sUiThreadTaskExecutor;
    private static final Object sPreNativeTaskRunnerLock = new Object();
    private static List<TaskRunnerImpl> sPreNativeTaskRunners = new ArrayList();
    private static ChromeThreadPoolExecutor sPrenativeThreadPoolExecutor = new ChromeThreadPoolExecutor();
    private static final ThreadPoolTaskExecutor sThreadPoolTaskExecutor = new ThreadPoolTaskExecutor();

    public static boolean canRunTaskImmediately(int i16) {
        return getTaskExecutorForTraits(i16).canRunTaskImmediately(i16);
    }

    public static SequencedTaskRunner createSequencedTaskRunner(int i16) {
        return getTaskExecutorForTraits(i16).createSequencedTaskRunner(i16);
    }

    public static SingleThreadTaskRunner createSingleThreadTaskRunner(int i16) {
        return getTaskExecutorForTraits(i16).createSingleThreadTaskRunner(i16);
    }

    public static TaskRunner createTaskRunner(int i16) {
        return getTaskExecutorForTraits(i16).createTaskRunner(i16);
    }

    public static void flushJobsAndResetForTesting() throws InterruptedException {
        ChromeThreadPoolExecutor chromeThreadPoolExecutor = sPrenativeThreadPoolExecutor;
        int size = chromeThreadPoolExecutor.getQueue().size() + chromeThreadPoolExecutor.getActiveCount();
        if (size > 0) {
            chromeThreadPoolExecutor.shutdownNow();
            chromeThreadPoolExecutor.awaitTermination(1L, TimeUnit.SECONDS);
            sPrenativeThreadPoolExecutor = new ChromeThreadPoolExecutor();
        }
        synchronized (sPreNativeTaskRunnerLock) {
            List<TaskRunnerImpl> list = sPreNativeTaskRunners;
            if (list != null) {
                Iterator<TaskRunnerImpl> it = list.iterator();
                while (it.hasNext()) {
                    size += it.next().clearTaskQueueForTesting();
                }
            }
            sTestIterationForTesting++;
        }
        resetPrenativeThreadPoolExecutorForTesting();
        if (size > 0) {
            Log.w(TAG, "%d background task(s) existed after test finished.", Integer.valueOf(size));
        }
    }

    public static Executor getPrenativeThreadPoolExecutor() {
        return sPrenativeThreadPoolExecutorForTesting != null ? sPrenativeThreadPoolExecutorForTesting : sPrenativeThreadPoolExecutor;
    }

    private static TaskExecutor getTaskExecutorForTraits(int i16) {
        if (i16 < 6) {
            return sThreadPoolTaskExecutor;
        }
        if (sUiThreadTaskExecutor == null) {
            ThreadUtils.getUiThreadHandler();
        }
        return sUiThreadTaskExecutor;
    }

    private static void onNativeSchedulerReady() {
        List<TaskRunnerImpl> list;
        if (sNativeInitialized) {
            return;
        }
        sNativeInitialized = true;
        synchronized (sPreNativeTaskRunnerLock) {
            list = sPreNativeTaskRunners;
            sPreNativeTaskRunners = null;
        }
        Iterator<TaskRunnerImpl> it = list.iterator();
        while (it.hasNext()) {
            it.next().initNativeTaskRunner();
        }
    }

    public static void onUiThreadReady(Handler handler) {
        sUiThreadTaskExecutor = new UiThreadTaskExecutor(handler);
    }

    public static void postDelayedTask(int i16, Runnable runnable, long j16) {
        getTaskExecutorForTraits(i16).postDelayedTask(i16, runnable, j16);
    }

    public static void postTask(int i16, Runnable runnable) {
        postDelayedTask(i16, runnable, 0L);
    }

    public static boolean registerPreNativeTaskRunner(TaskRunnerImpl taskRunnerImpl) {
        synchronized (sPreNativeTaskRunnerLock) {
            List<TaskRunnerImpl> list = sPreNativeTaskRunners;
            if (list == null) {
                return false;
            }
            list.add(taskRunnerImpl);
            return true;
        }
    }

    public static void resetPrenativeThreadPoolExecutorForTesting() {
        sPrenativeThreadPoolExecutorForTesting = null;
    }

    public static void resetUiThreadForTesting() {
        sUiThreadTaskExecutor = null;
    }

    public static void runOrPostTask(int i16, Runnable runnable) {
        if (getTaskExecutorForTraits(i16).canRunTaskImmediately(i16)) {
            runnable.run();
        } else {
            postTask(i16, runnable);
        }
    }

    @Deprecated
    public static <T> T runSynchronously(int i16, Callable<T> callable) {
        return (T) runSynchronouslyInternal(i16, new FutureTask(callable));
    }

    private static <T> T runSynchronouslyInternal(int i16, FutureTask<T> futureTask) {
        runOrPostTask(i16, futureTask);
        try {
            return futureTask.get();
        } catch (Exception e16) {
            throw new RuntimeException(e16);
        }
    }

    public static void setPrenativeThreadPoolExecutorForTesting(Executor executor) {
        sPrenativeThreadPoolExecutorForTesting = executor;
        ResettersForTesting.register(new PostTask$$a());
    }

    @Deprecated
    public static void runSynchronously(int i16, Runnable runnable) {
        runSynchronouslyInternal(i16, new FutureTask(runnable, null));
    }
}
