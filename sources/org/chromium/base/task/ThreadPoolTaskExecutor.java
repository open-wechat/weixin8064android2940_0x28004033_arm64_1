package org.chromium.base.task;

/* loaded from: classes11.dex */
class ThreadPoolTaskExecutor implements TaskExecutor {
    private static final int TRAITS_COUNT = 6;
    private final TaskRunner[] mTraitsToRunnerMap = new TaskRunner[6];

    public ThreadPoolTaskExecutor() {
        for (int i16 = 0; i16 < 6; i16++) {
            this.mTraitsToRunnerMap[i16] = createTaskRunner(i16 + 0);
        }
    }

    @Override // org.chromium.base.task.TaskExecutor
    public boolean canRunTaskImmediately(int i16) {
        return false;
    }

    @Override // org.chromium.base.task.TaskExecutor
    public SequencedTaskRunner createSequencedTaskRunner(int i16) {
        return new SequencedTaskRunnerImpl(i16);
    }

    @Override // org.chromium.base.task.TaskExecutor
    public SingleThreadTaskRunner createSingleThreadTaskRunner(int i16) {
        return new SingleThreadTaskRunnerImpl(null, i16);
    }

    @Override // org.chromium.base.task.TaskExecutor
    public TaskRunner createTaskRunner(int i16) {
        return new TaskRunnerImpl(i16);
    }

    @Override // org.chromium.base.task.TaskExecutor
    public void postDelayedTask(int i16, Runnable runnable, long j16) {
        this.mTraitsToRunnerMap[i16 + 0].postDelayedTask(runnable, j16);
    }
}
