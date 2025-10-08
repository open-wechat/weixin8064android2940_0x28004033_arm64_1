package wn5;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes11.dex */
public final class n extends AtomicLong implements ThreadFactory {

    /* renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f394049e = new m();

    /* renamed from: d, reason: collision with root package name */
    public final String f394050d;

    public n(String str) {
        this.f394050d = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f394050d + incrementAndGet());
        thread.setDaemon(true);
        return thread;
    }
}
