package com.tencent.matrix.resource.watcher;

/* loaded from: classes11.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ActivityRefWatcher$2 f34388d;

    public c(ActivityRefWatcher$2 activityRefWatcher$2) {
        this.f34388d = activityRefWatcher$2;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        this.f34388d.f34385d.d();
    }
}
