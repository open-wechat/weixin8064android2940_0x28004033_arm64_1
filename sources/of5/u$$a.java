package of5;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes8.dex */
public final /* synthetic */ class u$$a implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "WVAThread.main");
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        return thread;
    }
}
