package org.chromium.base.task;

import android.os.Binder;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.base.Log;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.base.metrics.RecordHistogram;

/* loaded from: classes11.dex */
public abstract class AsyncTask<Result> {
    private static final String GET_STATUS_UMA_HISTOGRAM = "Android.Jank.AsyncTaskGetOnUiThreadStatus";
    private static final String TAG = "AsyncTask";
    private final AsyncTask<Result>.NamedFutureTask mFuture;
    private final Callable<Result> mWorker;
    public static final Executor THREAD_POOL_EXECUTOR = new AsyncTask$$b();
    public static final Executor SERIAL_EXECUTOR = new SerialExecutor();
    private static final StealRunnableHandler STEAL_RUNNABLE_HANDLER = new StealRunnableHandler();
    private volatile int mStatus = 0;
    private final AtomicBoolean mCancelled = new AtomicBoolean();
    private final AtomicBoolean mTaskInvoked = new AtomicBoolean();
    private int mIterationIdForTesting = PostTask.sTestIterationForTesting;

    /* renamed from: org.chromium.base.task.AsyncTask$1 */
    public class AnonymousClass1 implements Callable<Result> {
        public AnonymousClass1() {
        }

        @Override // java.util.concurrent.Callable
        public Result call() {
            AsyncTask.this.mTaskInvoked.set(true);
            Result result = null;
            try {
                result = (Result) AsyncTask.this.doInBackground();
                Binder.flushPendingCommands();
                return result;
            } finally {
            }
        }
    }

    public class NamedFutureTask extends FutureTask<Result> {
        public NamedFutureTask(Callable<Result> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                AsyncTask.this.postResultIfNotInvoked(get());
            } catch (InterruptedException e16) {
                Log.w(AsyncTask.TAG, e16.toString());
            } catch (CancellationException unused) {
                AsyncTask.this.postResultIfNotInvoked(null);
            } catch (ExecutionException e17) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e17.getCause());
            }
        }

        public Class getBlamedClass() {
            return AsyncTask.this.getClass();
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            try {
                TraceEvent traceEventScoped = TraceEvent.scoped("AsyncTask.run: ".concat(AsyncTask.this.mFuture.getBlamedClass().getName()));
                try {
                    super.run();
                    if (traceEventScoped != null) {
                        traceEventScoped.close();
                    }
                } finally {
                }
            } finally {
                Thread.interrupted();
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Status {
        public static final int FINISHED = 2;
        public static final int NUM_ENTRIES = 3;
        public static final int PENDING = 0;
        public static final int RUNNING = 1;
    }

    public static class StealRunnableHandler implements RejectedExecutionHandler {
        private StealRunnableHandler() {
        }

        public /* synthetic */ StealRunnableHandler(a aVar) {
            this();
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(runnable);
        }
    }

    public AsyncTask() {
        AnonymousClass1 anonymousClass1 = new Callable<Result>() { // from class: org.chromium.base.task.AsyncTask.1
            public AnonymousClass1() {
            }

            @Override // java.util.concurrent.Callable
            public Result call() {
                AsyncTask.this.mTaskInvoked.set(true);
                Result result = null;
                try {
                    result = (Result) AsyncTask.this.doInBackground();
                    Binder.flushPendingCommands();
                    return result;
                } finally {
                }
            }
        };
        this.mWorker = anonymousClass1;
        this.mFuture = new NamedFutureTask(anonymousClass1);
    }

    private void executionPreamble() {
        if (this.mStatus != 0) {
            int i16 = this.mStatus;
            if (i16 == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (i16 == 2) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.mStatus = 1;
        onPreExecute();
    }

    /* renamed from: finish */
    public void lambda$postResult$1(Result result) {
        if (isCancelled()) {
            onCancelled(result);
        } else {
            onPostExecute(result);
        }
        this.mStatus = 2;
    }

    public void postResult(final Result result) {
        if (this instanceof BackgroundOnlyAsyncTask) {
            this.mStatus = 2;
        } else if (this.mIterationIdForTesting == PostTask.sTestIterationForTesting) {
            ThreadUtils.postOnUiThread(new Runnable() { // from class: org.chromium.base.task.AsyncTask$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f321540d.lambda$postResult$1(result);
                }
            });
        }
    }

    public void postResultIfNotInvoked(Result result) {
        if (this.mTaskInvoked.get()) {
            return;
        }
        postResult(result);
    }

    public static void takeOverAndroidThreadPool() {
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) android.os.AsyncTask.THREAD_POOL_EXECUTOR;
        threadPoolExecutor.setRejectedExecutionHandler(STEAL_RUNNABLE_HANDLER);
        threadPoolExecutor.shutdown();
    }

    public final boolean cancel(boolean z16) {
        this.mCancelled.set(true);
        return this.mFuture.cancel(z16);
    }

    public abstract Result doInBackground();

    public final AsyncTask<Result> executeOnExecutor(Executor executor) {
        executionPreamble();
        executor.execute(this.mFuture);
        return this;
    }

    public final AsyncTask<Result> executeOnTaskRunner(TaskRunner taskRunner) {
        executionPreamble();
        taskRunner.postTask(this.mFuture);
        return this;
    }

    public final AsyncTask<Result> executeWithTaskTraits(int i16) {
        executionPreamble();
        PostTask.postTask(i16, this.mFuture);
        return this;
    }

    public final Result get() {
        String str;
        int umaStatus = getUmaStatus();
        if (umaStatus == 2 || !ThreadUtils.runningOnUiThread()) {
            return this.mFuture.get();
        }
        RecordHistogram.recordEnumeratedHistogram(GET_STATUS_UMA_HISTOGRAM, umaStatus, 3);
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        if (stackTrace.length > 1) {
            str = stackTrace[1].getClassName() + "." + stackTrace[1].getMethodName() + ".";
        } else {
            str = "";
        }
        TraceEvent traceEventScoped = TraceEvent.scoped(str + "AsyncTask.get");
        try {
            Result result = this.mFuture.get();
            if (traceEventScoped == null) {
                return result;
            }
            traceEventScoped.close();
            return result;
        } catch (Throwable th6) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public final int getStatus() {
        return this.mStatus;
    }

    public final int getUmaStatus() {
        if (this.mStatus != 1 || this.mTaskInvoked.get()) {
            return this.mStatus;
        }
        return 0;
    }

    public final boolean isCancelled() {
        return this.mCancelled.get();
    }

    public void onCancelled() {
    }

    public abstract void onPostExecute(Result result);

    public void onPreExecute() {
    }

    public void onCancelled(Result result) {
        onCancelled();
    }

    public final Result get(long j16, TimeUnit timeUnit) {
        String str;
        int umaStatus = getUmaStatus();
        if (umaStatus != 2 && ThreadUtils.runningOnUiThread()) {
            RecordHistogram.recordEnumeratedHistogram(GET_STATUS_UMA_HISTOGRAM, umaStatus, 3);
            StackTraceElement[] stackTrace = new Exception().getStackTrace();
            if (stackTrace.length > 1) {
                str = stackTrace[1].getClassName() + "." + stackTrace[1].getMethodName() + ".";
            } else {
                str = "";
            }
            TraceEvent traceEventScoped = TraceEvent.scoped(str + "AsyncTask.get");
            try {
                Result result = this.mFuture.get(j16, timeUnit);
                if (traceEventScoped == null) {
                    return result;
                }
                traceEventScoped.close();
                return result;
            } catch (Throwable th6) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        }
        return this.mFuture.get(j16, timeUnit);
    }
}
