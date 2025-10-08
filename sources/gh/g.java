package gh;

import android.os.Process;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f247103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f247104e;

    public g(AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, String str) {
        this.f247103d = atomicInteger;
        this.f247104e = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        this.f247103d.set(Process.myTid());
        while (!this.f247104e.get()) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
        }
    }
}
