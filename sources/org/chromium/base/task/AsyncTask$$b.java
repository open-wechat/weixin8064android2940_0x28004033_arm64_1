package org.chromium.base.task;

import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public final /* synthetic */ class AsyncTask$$b implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        PostTask.postTask(1, runnable);
    }
}
