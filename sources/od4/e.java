package od4;

import com.tencent.mm.plugin.voip.video.GLTextureView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes11.dex */
public abstract class e implements i {

    /* renamed from: a */
    public final int[] f318782a;

    /* renamed from: b */
    public final /* synthetic */ GLTextureView f318783b;

    public e(GLTextureView gLTextureView, int[] iArr) {
        this.f318783b = gLTextureView;
        if (gLTextureView.f166996o == 2) {
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i16 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i16);
            iArr2[i16] = 12352;
            iArr2[length] = 4;
            iArr2[length + 1] = 12344;
            iArr = iArr2;
        }
        this.f318782a = iArr;
    }

    @Override // od4.i
    public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
        EGLConfig eGLConfig;
        int[] iArr = new int[1];
        if (!egl10.eglChooseConfig(eGLDisplay, this.f318782a, null, 0, iArr)) {
            throw new IllegalArgumentException("eglChooseConfig failed");
        }
        int i16 = 0;
        int i17 = iArr[0];
        if (i17 <= 0) {
            throw new IllegalArgumentException("No configs match configSpec");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i17];
        if (!egl10.eglChooseConfig(eGLDisplay, this.f318782a, eGLConfigArr, i17, iArr)) {
            throw new IllegalArgumentException("eglChooseConfig#2 failed");
        }
        f fVar = (f) this;
        while (true) {
            if (i16 >= i17) {
                eGLConfig = null;
                break;
            }
            eGLConfig = eGLConfigArr[i16];
            int iA = fVar.a(egl10, eGLDisplay, eGLConfig, 12325, 0);
            int iA2 = fVar.a(egl10, eGLDisplay, eGLConfig, 12326, 0);
            if (iA >= fVar.f318790h && iA2 >= fVar.f318791i) {
                int iA3 = fVar.a(egl10, eGLDisplay, eGLConfig, 12324, 0);
                int iA4 = fVar.a(egl10, eGLDisplay, eGLConfig, 12323, 0);
                int iA5 = fVar.a(egl10, eGLDisplay, eGLConfig, 12322, 0);
                int iA6 = fVar.a(egl10, eGLDisplay, eGLConfig, 12321, 0);
                if (iA3 == fVar.f318786d && iA4 == fVar.f318787e && iA5 == fVar.f318788f && iA6 == fVar.f318789g) {
                    break;
                }
            }
            i16++;
        }
        if (eGLConfig != null) {
            return eGLConfig;
        }
        throw new IllegalArgumentException("No config chosen");
    }
}
