package ls0;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.view.Surface;

/* loaded from: classes13.dex */
public final class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f299881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f299882e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Surface f299883f;

    public o2(int i16, int i17, Surface surface) {
        this.f299881d = i16;
        this.f299882e = i17;
        this.f299883f = surface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w2 w2Var = w2.f300102d;
        w2.f300118w = this.f299881d;
        w2.f300117v = this.f299882e;
        if (w2.f300105g != null && w2.f300109n == null) {
            int[] iArr = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344};
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            um0.h hVar = w2.f300105g;
            if (!EGL14.eglChooseConfig(hVar != null ? hVar.f374256a : null, iArr, 0, eGLConfigArr, 0, 1, iArr2, 0) || iArr2[0] == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasMJCaptureSessionPreload", "eglChooseConfig failed", null);
            }
            w2.f300109n = EGL14.eglCreateWindowSurface(hVar != null ? hVar.f374256a : null, eGLConfigArr[0], this.f299883f, new int[]{12344}, 0);
            w2.f300113r = true;
            w2.f300114s = m2.f299814e;
        }
    }
}
