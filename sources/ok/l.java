package ok;

import android.text.TextUtils;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class l implements ThreadFactory {

    /* renamed from: d, reason: collision with root package name */
    public final ThreadGroup f320315d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f320316e;

    /* renamed from: f, reason: collision with root package name */
    public String f320317f;

    public l() {
        this.f320316e = new AtomicInteger(1);
        this.f320317f = "";
        this.f320315d = new ThreadGroup("AUDIO_MIX_THREAD_POOL_GROUP");
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (TextUtils.isEmpty(this.f320317f)) {
            this.f320317f = "audio_mix_thread#";
        }
        Thread thread = new Thread(this.f320315d, runnable, this.f320317f + this.f320316e.getAndIncrement(), 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        return thread;
    }

    public l(String str, String str2) {
        this.f320316e = new AtomicInteger(1);
        this.f320317f = "";
        this.f320315d = new ThreadGroup(str);
        this.f320317f = str2;
    }
}
