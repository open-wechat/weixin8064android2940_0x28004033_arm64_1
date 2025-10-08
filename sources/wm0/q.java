package wm0;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vn.d1;

/* loaded from: classes13.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f393543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f393544e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f393545f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f393546g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f393547h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Looper f393548i;

    public q(r rVar, long j16, long j17, Context context, int i16, Looper looper) {
        this.f393543d = rVar;
        this.f393544e = j16;
        this.f393545f = j17;
        this.f393546g = context;
        this.f393547h = i16;
        this.f393548i = looper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f393543d.getClass();
        Long lValueOf = Long.valueOf(this.f393544e);
        Long lValueOf2 = Long.valueOf(Thread.currentThread().getId());
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.SightCamera.OpenCameraThread", "Start Open Camera thread[parent:%d this:%d] time:%d", lValueOf, lValueOf2, Long.valueOf(System.currentTimeMillis() - this.f393545f));
        r rVar = this.f393543d;
        Object obj = rVar.f393549a;
        Context context = this.f393546g;
        int i16 = this.f393547h;
        Looper looper = this.f393548i;
        long j16 = this.f393545f;
        synchronized (obj) {
            try {
                rVar.f393551c = vn.i.d(context, i16, looper);
            } catch (Exception e16) {
                m2.e("MicroMsg.SightCamera.OpenCameraThread", "openCamera failed e:%s", e16.getMessage());
                rVar.f393551c = null;
            }
            if (!rVar.f393550b || rVar.f393551c == null) {
                rVar.f393549a.notify();
            } else {
                m2.e("MicroMsg.SightCamera.OpenCameraThread", "thread time out now, release camera :%d ", Long.valueOf(System.currentTimeMillis() - j16));
                try {
                    vn.h hVar = rVar.f393551c;
                    kotlin.jvm.internal.o.d(hVar);
                    d1 d1Var = hVar.f384825a;
                    d1Var.g(null);
                    d1Var.l();
                    d1Var.d();
                    rVar.f393551c = null;
                } catch (Exception e17) {
                    m2.e("MicroMsg.SightCamera.OpenCameraThread", "realease Camera failed e:%s", e17.getMessage());
                }
                rVar.f393549a.notify();
            }
        }
    }
}
