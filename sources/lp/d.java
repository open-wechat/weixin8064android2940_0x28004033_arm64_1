package lp;

import com.tencent.mm.dynamicbackground.view.GameGLSurfaceView;

/* loaded from: classes7.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f298953d;

    public d(e eVar) {
        this.f298953d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f298953d;
        GameGLSurfaceView gameGLSurfaceView = eVar.f298954d.f298964i;
        if (gameGLSurfaceView != null) {
            gameGLSurfaceView.b();
        }
        GameGLSurfaceView gameGLSurfaceView2 = eVar.f298954d.f298964i;
        if (gameGLSurfaceView2 != null) {
            gameGLSurfaceView2.setVisibility(4);
        }
    }
}
