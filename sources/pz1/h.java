package pz1;

import android.graphics.Point;
import android.os.SystemClock;
import com.tencent.mm.plugin.facedetect.model.n0;
import com.tencent.mm.plugin.facedetect.views.FaceDetectCameraView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f331895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f331896e;

    public h(m mVar, long j16) {
        this.f331896e = mVar;
        this.f331895d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f331896e.f331903d.f94571u) {
            long j16 = this.f331895d;
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.FaceDetectCameraView", "hy: enter worker thread. using %d ms", Long.valueOf(SystemClock.elapsedRealtime() - j16));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            m mVar = this.f331896e;
            n0 n0Var = mVar.f331900a;
            if (n0Var == null) {
                m2.e("MicroMsg.FaceDetectCameraView", "hy: already released", null);
                if (this.f331896e.f331903d.f94575y != null) {
                    x3.h(new e(this));
                }
                return;
            }
            try {
                FaceDetectCameraView faceDetectCameraView = mVar.f331903d;
                int i16 = faceDetectCameraView.f94573w;
                int i17 = faceDetectCameraView.f94574x;
                n0Var.getClass();
                n0Var.f94484e = new Point(i16, i17);
                m mVar2 = this.f331896e;
                n0 n0Var2 = mVar2.f331900a;
                if (!(n0Var2.f94481b != null && n0Var2.f94488i)) {
                    n0Var2.a(mVar2.f331903d.f94562i, true, 4);
                }
                m mVar3 = this.f331896e;
                FaceDetectCameraView.F(mVar3.f331903d, mVar3.f331900a.f94483d);
                m mVar4 = this.f331896e;
                mVar4.f331900a.d(mVar4.f331903d.f94562i);
                m mVar5 = this.f331896e;
                mVar5.f331900a.c(mVar5.f331901b);
                if (this.f331896e.f331903d.f94575y != null) {
                    x3.h(new f(this));
                }
                m2.j("MicroMsg.FaceDetectCameraView", "hy: opened and start preview. use: %d ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                FaceDetectCameraView.E(this.f331896e.f331903d);
            } catch (Exception e16) {
                m2.n("MicroMsg.FaceDetectCameraView", e16, "hy: exception caused", new Object[0]);
                if (this.f331896e.f331903d.f94575y != null) {
                    x3.h(new g(this));
                }
            }
        }
    }
}
