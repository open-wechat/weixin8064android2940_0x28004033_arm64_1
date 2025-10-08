package ls0;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import com.tencent.maas.camstudio.MJCaptureSession;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes13.dex */
public final class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f300008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f300009e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f300010f;

    public t2(w2 w2Var, boolean z16, kotlin.jvm.internal.h0 h0Var) {
        this.f300008d = w2Var;
        this.f300009e = z16;
        this.f300010f = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w2 w2Var = w2.f300102d;
        w2.f300106h = new lm0.c(false, 24L);
        lm0.c cVar = w2.f300106h;
        SurfaceTexture surfaceTexture = new SurfaceTexture(cVar != null ? cVar.f298746e : 0);
        w2.f300107i = surfaceTexture;
        Handler handler = w2.f300111p;
        w2 w2Var2 = this.f300008d;
        surfaceTexture.setOnFrameAvailableListener(w2Var2, handler);
        w2.f300112q = new Surface(w2.f300107i);
        w2.f300120y = new CountDownLatch(1);
        MJCaptureSession mJCaptureSession = new MJCaptureSession(this.f300009e, (yf.c) this.f300010f.f292782d, w2Var2);
        Boolean boolValueOf = Boolean.valueOf(mJCaptureSession.f29421a);
        w2.D = boolValueOf;
        if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE)) {
            w2.f300108m = new n2();
            w2.f300114s = m2.f299815f;
            w2.f300104f = mJCaptureSession;
        } else {
            mJCaptureSession.a();
        }
        CountDownLatch countDownLatch = w2.f300120y;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }
}
