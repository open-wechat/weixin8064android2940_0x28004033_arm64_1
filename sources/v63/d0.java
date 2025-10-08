package v63;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vn.d1;

/* loaded from: classes13.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f379360d;

    /* renamed from: e */
    public final /* synthetic */ long f379361e;

    /* renamed from: f */
    public final /* synthetic */ Context f379362f;

    /* renamed from: g */
    public final /* synthetic */ int f379363g;

    /* renamed from: h */
    public final /* synthetic */ e0 f379364h;

    public d0(e0 e0Var, long j16, long j17, Context context, int i16) {
        this.f379364h = e0Var;
        this.f379360d = j16;
        this.f379361e = j17;
        this.f379362f = context;
        this.f379363g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Long lValueOf = Long.valueOf(this.f379360d);
        Long lValueOf2 = Long.valueOf(Thread.currentThread().getId());
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.SightCamera.OpenCameraThread", "Start Open Camera thread[parent:%d this:%d] time:%d", lValueOf, lValueOf2, Long.valueOf(System.currentTimeMillis() - this.f379361e));
        synchronized (this.f379364h.f379365a) {
            try {
                this.f379364h.f379367c = vn.i.d(this.f379362f, this.f379363g, Looper.getMainLooper());
            } catch (Exception e16) {
                m2.e("MicroMsg.SightCamera.OpenCameraThread", "openCamera failed e:%s", e16.getMessage());
                this.f379364h.f379367c = null;
            }
            e0 e0Var = this.f379364h;
            if (!e0Var.f379366b || e0Var.f379367c == null) {
                this.f379364h.f379365a.notify();
            } else {
                m2.e("MicroMsg.SightCamera.OpenCameraThread", "thread time out now, release camera :%d ", Long.valueOf(System.currentTimeMillis() - this.f379361e));
                try {
                    d1 d1Var = this.f379364h.f379367c.f384825a;
                    d1Var.g(null);
                    d1Var.l();
                    d1Var.d();
                    this.f379364h.f379367c = null;
                } catch (Exception e17) {
                    m2.e("MicroMsg.SightCamera.OpenCameraThread", "realease Camera failed e:%s", e17.getMessage());
                }
                this.f379364h.f379365a.notify();
            }
        }
    }
}
