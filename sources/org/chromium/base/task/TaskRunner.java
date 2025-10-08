package org.chromium.base.task;

/* loaded from: classes11.dex */
public interface TaskRunner {
    void postDelayedTask(Runnable runnable, long j16);

    void postTask(Runnable runnable);
}
