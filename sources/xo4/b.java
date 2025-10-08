package xo4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public CountDownLatch f425745a = null;

    public void a() {
        CountDownLatch countDownLatch = this.f425745a;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.f425745a = null;
        }
    }

    public void b(long j16, Runnable runnable) {
        m2.j("MicroMsg.SyncJob", "doAsSyncJob", null);
        if (this.f425745a == null) {
            this.f425745a = new CountDownLatch(1);
        }
        x3.h(runnable);
        m2.j("MicroMsg.SyncJob", "doAsSyncJob postToMainThread", null);
        CountDownLatch countDownLatch = this.f425745a;
        if (countDownLatch != null) {
            try {
                countDownLatch.await(j16, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e16) {
                m2.s("MicroMsg.SyncJob", e16.getMessage(), null);
                m2.n("MicroMsg.SyncJob", e16, "", new Object[0]);
            }
        }
    }
}
