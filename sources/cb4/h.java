package cb4;

import android.opengl.GLES20;
import com.tencent.mm.mediaplus.VideoSoftDecoderJni;
import com.tencent.tav.decoder.RenderContext;

/* loaded from: classes13.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f21837d;

    public h(l lVar) {
        this.f21837d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f21837d;
        d dVar = lVar.f21852k;
        if (dVar != null) {
            GLES20.glDeleteTextures(3, new int[]{dVar.f21820j, dVar.f21821k, dVar.f21822l}, 0);
            GLES20.glDeleteProgram(dVar.f21813c);
        }
        RenderContext renderContext = lVar.f21844c;
        if (renderContext != null) {
            renderContext.release();
        }
        lVar.f21842a.quit();
        VideoSoftDecoderJni.nDestroy(lVar.f21853l);
        lVar.f21853l = 0L;
    }
}
