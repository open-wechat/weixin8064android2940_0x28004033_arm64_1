package xq0;

import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceHolder;

/* loaded from: classes6.dex */
public final class m4 implements SurfaceHolder.Callback {
    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder p06, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(p06, "p0");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingPluginLayout", "surfaceChanged " + p06.getSurfaceFrame().width() + ' ' + p06.getSurfaceFrame().height(), null);
        ls0.w2 w2Var = ls0.w2.f300102d;
        Surface surface = p06.getSurface();
        kotlin.jvm.internal.o.f(surface, "getSurface(...)");
        int iWidth = p06.getSurfaceFrame().width();
        int iHeight = p06.getSurfaceFrame().height();
        Handler handler = ls0.w2.f300111p;
        if (handler != null) {
            handler.post(new ls0.o2(iHeight, iWidth, surface));
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingPluginLayout", "surfaceCreated " + p06.getSurfaceFrame().width() + ' ' + p06.getSurfaceFrame().height(), null);
        ls0.w2 w2Var = ls0.w2.f300102d;
        Surface surface = p06.getSurface();
        kotlin.jvm.internal.o.f(surface, "getSurface(...)");
        int iWidth = p06.getSurfaceFrame().width();
        int iHeight = p06.getSurfaceFrame().height();
        Handler handler = ls0.w2.f300111p;
        if (handler != null) {
            handler.post(new ls0.o2(iHeight, iWidth, surface));
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        ls0.w2 w2Var = ls0.w2.f300102d;
        Handler handler = ls0.w2.f300111p;
        if (handler != null) {
            handler.post(ls0.q2.f299937d);
        }
    }
}
