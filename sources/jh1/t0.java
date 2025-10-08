package jh1;

import com.tencent.wechat.aff.affroam.c2;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes7.dex */
public final class t0 implements c2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f280015a;

    public t0(CountDownLatch countDownLatch) {
        this.f280015a = countDownLatch;
    }

    @Override // com.tencent.wechat.aff.affroam.c2
    public final void complete(int i16) {
        this.f280015a.countDown();
    }
}
