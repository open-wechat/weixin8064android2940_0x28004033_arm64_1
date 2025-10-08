package ls0;

import android.opengl.EGLContext;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes13.dex */
public final class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EGLContext f299965d;

    public r2(EGLContext eGLContext) {
        this.f299965d = eGLContext;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w2 w2Var = w2.f300102d;
        EGLContext eGLContext = this.f299965d;
        w2.f300105g = eGLContext == null ? um0.g.l(um0.i.f374260a, null, null, 1, 1, null, 16, null) : um0.i.f374260a.k(null, null, 1, 1, eGLContext);
        CountDownLatch countDownLatch = w2.f300119x;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }
}
