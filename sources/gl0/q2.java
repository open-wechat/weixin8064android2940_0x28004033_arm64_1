package gl0;

import com.tencent.mm.sdk.platformtools.z9;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public final class q2 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f254174d;

    public q2(CountDownLatch countDownLatch) {
        this.f254174d = countDownLatch;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "disconnect done, proc=" + z9.f182650b, null);
        this.f254174d.countDown();
    }
}
