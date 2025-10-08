package org.chromium.base.task;

import android.os.Handler;

/* loaded from: classes11.dex */
public class UiThreadTaskExecutor implements TaskExecutor {
    private static boolean sRegistered;
    private final SingleThreadTaskRunner mBestEffortTaskRunner;
    private final SingleThreadTaskRunner mUserBlockingTaskRunner;
    private final SingleThreadTaskRunner mUserVisibleTaskRunner;

    public UiThreadTaskExecutor(Handler handler) {
        this.mBestEffortTaskRunner = new SingleThreadTaskRunnerImpl(handler, 6);
        this.mUserVisibleTaskRunner = new SingleThreadTaskRunnerImpl(handler, 7);
        this.mUserBlockingTaskRunner = new SingleThreadTaskRunnerImpl(handler, 8);
    }

    @Override // org.chromium.base.task.TaskExecutor
    public boolean canRunTaskImmediately(int i16) {
        return createSingleThreadTaskRunner(i16).belongsToCurrentThread();
    }

    @Override // org.chromium.base.task.TaskExecutor
    public SequencedTaskRunner createSequencedTaskRunner(int i16) {
        return createSingleThreadTaskRunner(i16);
    }

    @Override // org.chromium.base.task.TaskExecutor
    public SingleThreadTaskRunner createSingleThreadTaskRunner(int i16) {
        if (6 == i16) {
            return this.mBestEffortTaskRunner;
        }
        if (7 == i16) {
            return this.mUserVisibleTaskRunner;
        }
        if (8 == i16) {
            return this.mUserBlockingTaskRunner;
        }
        throw new RuntimeException();
    }

    @Override // org.chromium.base.task.TaskExecutor
    public TaskRunner createTaskRunner(int i16) {
        return createSingleThreadTaskRunner(i16);
    }

    @Override // org.chromium.base.task.TaskExecutor
    public void postDelayedTask(int i16, Runnable runnable, long j16) {
        createSingleThreadTaskRunner(i16).postDelayedTask(runnable, j16);
    }
}
