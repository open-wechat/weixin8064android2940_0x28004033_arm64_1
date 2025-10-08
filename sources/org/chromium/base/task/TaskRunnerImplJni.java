package org.chromium.base.task;

import org.chromium.base.task.TaskRunnerImpl;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class TaskRunnerImplJni implements TaskRunnerImpl.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.task.TaskRunnerImplJni.1
        public void setInstanceForTesting(TaskRunnerImpl.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            TaskRunnerImplJni.testInstance = natives;
        }
    };
    private static TaskRunnerImpl.Natives testInstance;

    /* renamed from: org.chromium.base.task.TaskRunnerImplJni$1 */
    public class AnonymousClass1 implements gn5.a {
        public void setInstanceForTesting(TaskRunnerImpl.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            TaskRunnerImplJni.testInstance = natives;
        }
    }

    public static TaskRunnerImpl.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            TaskRunnerImpl.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of TaskRunnerImpl.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new TaskRunnerImplJni();
    }

    @Override // org.chromium.base.task.TaskRunnerImpl.Natives
    public boolean belongsToCurrentThread(long j16) {
        return GEN_JNI.org_chromium_base_task_TaskRunnerImpl_belongsToCurrentThread(j16);
    }

    @Override // org.chromium.base.task.TaskRunnerImpl.Natives
    public void destroy(long j16) {
        GEN_JNI.org_chromium_base_task_TaskRunnerImpl_destroy(j16);
    }

    @Override // org.chromium.base.task.TaskRunnerImpl.Natives
    public long init(int i16, int i17) {
        return GEN_JNI.org_chromium_base_task_TaskRunnerImpl_init(i16, i17);
    }

    @Override // org.chromium.base.task.TaskRunnerImpl.Natives
    public void postDelayedTask(long j16, Runnable runnable, long j17, String str) {
        GEN_JNI.org_chromium_base_task_TaskRunnerImpl_postDelayedTask(j16, runnable, j17, str);
    }
}
