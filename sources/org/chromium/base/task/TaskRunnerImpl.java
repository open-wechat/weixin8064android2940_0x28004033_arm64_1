package org.chromium.base.task;

import android.os.Process;
import android.util.Pair;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.chromium.base.TraceEvent;
import org.chromium.base.annotations.JNINamespace;

@JNINamespace(LiteAppCenter.FRAMEWORK_TYPE_BASE)
/* loaded from: classes11.dex */
public class TaskRunnerImpl implements TaskRunner {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean mDidOneTimeInitialization;
    private volatile long mNativeTaskRunnerAndroid;
    private List<Pair<Runnable, Long>> mPreNativeDelayedTasks;
    private final Object mPreNativeTaskLock;
    private LinkedList<Runnable> mPreNativeTasks;
    protected final Runnable mRunPreNativeTaskClosure;
    private final int mTaskRunnerType;
    private final int mTaskTraits;
    private final String mTraceEvent;
    private static final ReferenceQueue<Object> sQueue = new ReferenceQueue<>();
    private static final Set<TaskRunnerCleaner> sCleaners = new HashSet();

    public interface Natives {
        boolean belongsToCurrentThread(long j16);

        void destroy(long j16);

        long init(int i16, int i17);

        void postDelayedTask(long j16, Runnable runnable, long j17, String str);
    }

    public static class TaskRunnerCleaner extends WeakReference<TaskRunnerImpl> {
        final long mNativePtr;

        public TaskRunnerCleaner(TaskRunnerImpl taskRunnerImpl) {
            super(taskRunnerImpl, TaskRunnerImpl.sQueue);
            this.mNativePtr = taskRunnerImpl.mNativeTaskRunnerAndroid;
        }

        public void destroy() {
            TaskRunnerImplJni.get().destroy(this.mNativePtr);
        }
    }

    public TaskRunnerImpl(int i16) {
        this(i16, "TaskRunnerImpl", 0);
        destroyGarbageCollectedTaskRunners();
    }

    private static void destroyGarbageCollectedTaskRunners() {
        while (true) {
            TaskRunnerCleaner taskRunnerCleaner = (TaskRunnerCleaner) sQueue.poll();
            if (taskRunnerCleaner == null) {
                return;
            }
            taskRunnerCleaner.destroy();
            Set<TaskRunnerCleaner> set = sCleaners;
            synchronized (set) {
                set.remove(taskRunnerCleaner);
            }
        }
    }

    private void oneTimeInitialization() {
        if (this.mDidOneTimeInitialization) {
            return;
        }
        this.mDidOneTimeInitialization = true;
        if (!PostTask.registerPreNativeTaskRunner(this)) {
            initNativeTaskRunner();
        } else {
            this.mPreNativeTasks = new LinkedList<>();
            this.mPreNativeDelayedTasks = new ArrayList();
        }
    }

    public Boolean belongsToCurrentThreadInternal() {
        synchronized (this.mPreNativeTaskLock) {
            oneTimeInitialization();
        }
        if (this.mNativeTaskRunnerAndroid == 0) {
            return null;
        }
        return Boolean.valueOf(TaskRunnerImplJni.get().belongsToCurrentThread(this.mNativeTaskRunnerAndroid));
    }

    public int clearTaskQueueForTesting() {
        int size;
        synchronized (this.mPreNativeTaskLock) {
            LinkedList<Runnable> linkedList = this.mPreNativeTasks;
            if (linkedList != null) {
                size = linkedList.size() + this.mPreNativeDelayedTasks.size();
                this.mPreNativeTasks.clear();
                this.mPreNativeDelayedTasks.clear();
            } else {
                size = 0;
            }
        }
        return size;
    }

    public void initNativeTaskRunner() {
        long jInit = TaskRunnerImplJni.get().init(this.mTaskRunnerType, this.mTaskTraits);
        synchronized (this.mPreNativeTaskLock) {
            LinkedList<Runnable> linkedList = this.mPreNativeTasks;
            if (linkedList != null) {
                Iterator<Runnable> it = linkedList.iterator();
                while (it.hasNext()) {
                    Runnable next = it.next();
                    TaskRunnerImplJni.get().postDelayedTask(jInit, next, 0L, next.getClass().getName());
                }
                this.mPreNativeTasks = null;
            }
            List<Pair<Runnable, Long>> list = this.mPreNativeDelayedTasks;
            if (list != null) {
                for (Pair<Runnable, Long> pair : list) {
                    TaskRunnerImplJni.get().postDelayedTask(jInit, (Runnable) pair.first, ((Long) pair.second).longValue(), pair.getClass().getName());
                }
                this.mPreNativeDelayedTasks = null;
            }
            this.mNativeTaskRunnerAndroid = jInit;
        }
        Set<TaskRunnerCleaner> set = sCleaners;
        synchronized (set) {
            set.add(new TaskRunnerCleaner(this));
        }
        destroyGarbageCollectedTaskRunners();
    }

    @Override // org.chromium.base.task.TaskRunner
    public void postDelayedTask(Runnable runnable, long j16) {
        if (this.mNativeTaskRunnerAndroid != 0) {
            TaskRunnerImplJni.get().postDelayedTask(this.mNativeTaskRunnerAndroid, runnable, j16, runnable.getClass().getName());
            return;
        }
        synchronized (this.mPreNativeTaskLock) {
            oneTimeInitialization();
            if (this.mNativeTaskRunnerAndroid != 0) {
                TaskRunnerImplJni.get().postDelayedTask(this.mNativeTaskRunnerAndroid, runnable, j16, runnable.getClass().getName());
                return;
            }
            if (j16 == 0) {
                this.mPreNativeTasks.add(runnable);
                schedulePreNativeTask();
            } else if (!schedulePreNativeDelayedTask(runnable, j16)) {
                this.mPreNativeDelayedTasks.add(new Pair<>(runnable, Long.valueOf(j16)));
            }
        }
    }

    @Override // org.chromium.base.task.TaskRunner
    public void postTask(Runnable runnable) {
        postDelayedTask(runnable, 0L);
    }

    public void runPreNativeTask() {
        TraceEvent traceEventScoped = TraceEvent.scoped(this.mTraceEvent);
        try {
            synchronized (this.mPreNativeTaskLock) {
                LinkedList<Runnable> linkedList = this.mPreNativeTasks;
                if (linkedList == null) {
                    if (traceEventScoped != null) {
                        traceEventScoped.close();
                        return;
                    }
                    return;
                }
                Runnable runnablePoll = linkedList.poll();
                int i16 = this.mTaskTraits;
                if (i16 == 0 || i16 == 1) {
                    Process.setThreadPriority(10);
                } else if (i16 == 2 || i16 == 3) {
                    Process.setThreadPriority(0);
                } else if (i16 == 4 || i16 == 5) {
                    Process.setThreadPriority(-1);
                }
                runnablePoll.run();
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
            }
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

    public boolean schedulePreNativeDelayedTask(Runnable runnable, long j16) {
        return false;
    }

    public void schedulePreNativeTask() {
        PostTask.getPrenativeThreadPoolExecutor().execute(this.mRunPreNativeTaskClosure);
    }

    public TaskRunnerImpl(int i16, String str, int i17) {
        this.mRunPreNativeTaskClosure = new Runnable() { // from class: org.chromium.base.task.TaskRunnerImpl$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f321543d.runPreNativeTask();
            }
        };
        this.mPreNativeTaskLock = new Object();
        this.mTaskTraits = i16;
        this.mTraceEvent = str + ".PreNativeTask.run";
        this.mTaskRunnerType = i17;
    }
}
