package lp;

import com.tencent.mm.dynamicbackground.view.GameGLSurfaceView;

/* loaded from: classes9.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameGLSurfaceView f298970d;

    public i(GameGLSurfaceView gameGLSurfaceView) {
        this.f298970d = gameGLSurfaceView;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = GameGLSurfaceView.f61783s;
        GameGLSurfaceView gameGLSurfaceView = this.f298970d;
        gameGLSurfaceView.getClass();
        gameGLSurfaceView.f61784d.set(true);
    }
}
