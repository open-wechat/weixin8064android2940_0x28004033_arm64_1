package vn5;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes11.dex */
public class a implements ThreadFactory {

    /* renamed from: d */
    public final /* synthetic */ ThreadFactory f385098d;

    public a(c cVar, ThreadFactory threadFactory) {
        this.f385098d = threadFactory;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f385098d.newThread(runnable);
        threadNewThread.setName(threadNewThread.getName() + " (Evictor)");
        return threadNewThread;
    }
}
