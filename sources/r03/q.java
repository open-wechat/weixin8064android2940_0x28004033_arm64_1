package r03;

import i40.f0;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class q implements f0 {

    /* renamed from: a */
    public final /* synthetic */ r f341315a;

    /* renamed from: b */
    public final /* synthetic */ CountDownLatch f341316b;

    public q(r rVar, CountDownLatch countDownLatch) {
        this.f341315a = rVar;
        this.f341316b = countDownLatch;
    }

    @Override // i40.f0
    public void fail() throws JSONException {
        n.f341303a.c(this.f341315a.f341287a, false, "start fail");
        this.f341316b.countDown();
    }

    @Override // i40.f0
    public void success() throws JSONException {
        n.f341303a.c(this.f341315a.f341287a, true, "");
        this.f341316b.countDown();
    }
}
