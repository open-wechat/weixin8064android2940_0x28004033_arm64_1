package pm0;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.e3;
import com.tencent.mm.sdk.platformtools.m2;
import javax.microedition.khronos.opengles.GL10;
import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public abstract class e extends c {
    public e(int i16, int i17) {
        super(0, 0, 0, 0, i16, i17);
    }

    @Override // pm0.c, android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        try {
            e3 e3Var = tm0.a.f365754a;
            synchronized (e3Var) {
                try {
                    e3Var.b();
                } catch (Exception e16) {
                    m2.n("MicroMsg.PreviewRenderSignal", e16, "markRendering error", new Object[0]);
                }
            }
            SurfaceTexture surfaceTexture = this.f328717i;
            if (surfaceTexture != null) {
                surfaceTexture.updateTexImage();
            }
        } catch (Exception e17) {
            m2.n("MicroMsg.Media.AbsSurfaceRenderer", e17, "updateTexImage error", new Object[0]);
        }
        if (this.f328719k) {
            this.f328719k = false;
        } else {
            super.onDrawFrame(gl10);
        }
    }

    public /* synthetic */ e(int i16, int i17, int i18, i iVar) {
        this(i16, (i18 & 2) != 0 ? 2 : i17);
    }
}
