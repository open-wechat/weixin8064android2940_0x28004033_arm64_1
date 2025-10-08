package o65;

import android.opengl.GLES20;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.RenderContext;

/* loaded from: classes13.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f316947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HandlerThread f316948e;

    public q(w wVar, HandlerThread handlerThread) {
        this.f316947d = wVar;
        this.f316948e = handlerThread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f316947d;
        wVar.f316956a.b();
        TextureInfo textureInfo = wVar.f316964i;
        if (textureInfo != null) {
            textureInfo.release();
        }
        y yVar = wVar.f316963h;
        if (yVar != null) {
            GLES20.glDeleteProgram(yVar.f316988c);
        }
        Surface surface = wVar.f316962g;
        if (surface != null) {
            surface.release();
        }
        RenderContext renderContext = wVar.f316961f;
        if (renderContext != null) {
            renderContext.release();
        }
        x xVar = wVar.f316973r;
        xVar.getClass();
        di5.l lVar = x.f316975k;
        if (lVar != null) {
            lVar.invoke(xVar);
        }
        HandlerThread handlerThread = this.f316948e;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        r65.b.c(wVar.c(), "destroyEGL finished", new Object[0]);
    }
}
