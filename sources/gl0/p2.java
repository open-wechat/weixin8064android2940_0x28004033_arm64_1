package gl0;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public final class p2 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f4.d f254166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f254167e;

    public p2(f4.d dVar, CountDownLatch countDownLatch) {
        this.f254166d = dVar;
        this.f254167e = countDownLatch;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "disconnect done, proc=" + ((String) this.f254166d.f225779b), null);
        this.f254167e.countDown();
    }
}
