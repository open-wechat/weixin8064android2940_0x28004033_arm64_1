package org.chromium.base.task;

/* loaded from: classes11.dex */
public final /* synthetic */ class PostTask$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        PostTask.sPrenativeThreadPoolExecutorForTesting = null;
    }
}
