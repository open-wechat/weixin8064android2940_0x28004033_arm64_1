package qm0;

import android.opengl.GLSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a implements GLSurfaceView.EGLConfigChooser {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f338062a = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};

    /* renamed from: b, reason: collision with root package name */
    public final int[] f338063b = new int[1];

    public a(int i16, int i17, int i18, int i19, int i26, int i27) {
    }

    public final int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i16, int i17) {
        int[] iArr = this.f338063b;
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i16, iArr) ? iArr[0] : i17;
    }

    @Override // android.opengl.GLSurfaceView.EGLConfigChooser
    public EGLConfig chooseConfig(EGL10 egl, EGLDisplay display) {
        o.g(egl, "egl");
        o.g(display, "display");
        int i16 = 1;
        int[] iArr = new int[1];
        egl.eglChooseConfig(display, this.f338062a, null, 0, iArr);
        int i17 = iArr[0];
        if (i17 <= 0) {
            throw new IllegalArgumentException("No configs match configSpec");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i17];
        egl.eglChooseConfig(display, this.f338062a, eGLConfigArr, i17, iArr);
        String str = String.format("%d configurations", Arrays.copyOf(new Object[]{Integer.valueOf(i17)}, 1));
        o.f(str, "format(...)");
        m2.j("MicroMsg.RenderConfigChooser", str, null);
        int i18 = 0;
        while (i18 < i17) {
            String str2 = String.format("Configuration %d:\n", Arrays.copyOf(new Object[]{Integer.valueOf(i18)}, i16));
            o.f(str2, "format(...)");
            m2.j("MicroMsg.RenderConfigChooser", str2, null);
            EGLConfig eGLConfig = eGLConfigArr[i18];
            o.d(eGLConfig);
            int[] iArr2 = {12320, 12321, 12322, 12323, 12324, 12325, 12326, 12327, 12328, 12329, 12330, 12331, 12332, 12333, 12334, 12335, 12336, 12337, 12338, 12339, 12340, 12343, 12342, 12341, 12345, 12346, 12347, 12348, 12349, 12350, 12351, 12352, 12354};
            String[] strArr = {"EGL_BUFFER_SIZE", "EGL_ALPHA_SIZE", "EGL_BLUE_SIZE", "EGL_GREEN_SIZE", "EGL_RED_SIZE", "EGL_DEPTH_SIZE", "EGL_STENCIL_SIZE", "EGL_CONFIG_CAVEAT", "EGL_CONFIG_ID", "EGL_LEVEL", "EGL_MAX_PBUFFER_HEIGHT", "EGL_MAX_PBUFFER_PIXELS", "EGL_MAX_PBUFFER_WIDTH", "EGL_NATIVE_RENDERABLE", "EGL_NATIVE_VISUAL_ID", "EGL_NATIVE_VISUAL_TYPE", "EGL_PRESERVED_RESOURCES", "EGL_SAMPLES", "EGL_SAMPLE_BUFFERS", "EGL_SURFACE_TYPE", "EGL_TRANSPARENT_TYPE", "EGL_TRANSPARENT_RED_VALUE", "EGL_TRANSPARENT_GREEN_VALUE", "EGL_TRANSPARENT_BLUE_VALUE", "EGL_BIND_TO_TEXTURE_RGB", "EGL_BIND_TO_TEXTURE_RGBA", "EGL_MIN_SWAP_INTERVAL", "EGL_MAX_SWAP_INTERVAL", "EGL_LUMINANCE_SIZE", "EGL_ALPHA_MASK_SIZE", "EGL_COLOR_BUFFER_TYPE", "EGL_RENDERABLE_TYPE", "EGL_CONFORMANT"};
            int[] iArr3 = new int[i16];
            int i19 = 0;
            for (int i26 = 33; i19 < i26; i26 = 33) {
                int i27 = iArr2[i19];
                String str3 = strArr[i19];
                egl.eglGetConfigAttrib(display, eGLConfig, i27, iArr3);
                i19++;
            }
            i18++;
            i16 = 1;
        }
        for (int i28 = 0; i28 < i17; i28++) {
            EGLConfig eGLConfig2 = eGLConfigArr[i28];
            o.d(eGLConfig2);
            int iA = a(egl, display, eGLConfig2, 12325, 0);
            int iA2 = a(egl, display, eGLConfig2, 12326, 0);
            if (iA >= 0 && iA2 >= 0) {
                int iA3 = a(egl, display, eGLConfig2, 12324, 0);
                int iA4 = a(egl, display, eGLConfig2, 12323, 0);
                int iA5 = a(egl, display, eGLConfig2, 12322, 0);
                int iA6 = a(egl, display, eGLConfig2, 12321, 0);
                if (iA3 == 5 && iA4 == 6 && iA5 == 5 && iA6 == 0) {
                    return eGLConfig2;
                }
            }
        }
        return null;
    }
}
