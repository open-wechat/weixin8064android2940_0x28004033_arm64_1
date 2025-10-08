package r03;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k f341301d = new k();

    public k() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws InterruptedException {
        while (true) {
            a aVar = (a) n.f341305c.take();
            m2.j("LiteAppTestService", "consumer " + aVar, null);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            aVar.a(countDownLatch);
            countDownLatch.await();
        }
    }
}
