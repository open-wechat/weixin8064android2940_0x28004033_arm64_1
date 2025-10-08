package od4;

import com.tencent.mm.plugin.voip.video.GLTextureView;
import java.util.Objects;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes11.dex */
public class g implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GLTextureView f318794a;

    public g(GLTextureView gLTextureView, d dVar) {
        this.f318794a = gLTextureView;
    }

    @Override // od4.j
    public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        int i16 = this.f318794a.f166996o;
        int[] iArr = {12440, i16, 12344};
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        if (i16 == 0) {
            iArr = null;
        }
        return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
    }

    @Override // od4.j
    public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
        if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
            return;
        }
        Objects.toString(eGLDisplay);
        Objects.toString(eGLContext);
        Thread.currentThread().getId();
    }
}
