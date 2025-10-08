package lp;

import com.tencent.mm.dynamicbackground.view.GameGLSurfaceView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes11.dex */
public class k extends j {

    /* renamed from: b, reason: collision with root package name */
    public final int[] f298972b;

    /* renamed from: c, reason: collision with root package name */
    public final int f298973c;

    /* renamed from: d, reason: collision with root package name */
    public final int f298974d;

    /* renamed from: e, reason: collision with root package name */
    public final int f298975e;

    /* renamed from: f, reason: collision with root package name */
    public final int f298976f;

    /* renamed from: g, reason: collision with root package name */
    public final int f298977g;

    /* renamed from: h, reason: collision with root package name */
    public final int f298978h;

    public k(GameGLSurfaceView gameGLSurfaceView, int i16, int i17, int i18, int i19, int i26, int i27) {
        super(gameGLSurfaceView, new int[]{12324, i16, 12323, i17, 12322, i18, 12321, i19, 12325, i26, 12326, i27, 12344});
        this.f298972b = new int[1];
        this.f298973c = i16;
        this.f298974d = i17;
        this.f298975e = i18;
        this.f298976f = i19;
        this.f298977g = i26;
        this.f298978h = i27;
    }

    public final int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i16, int i17) {
        int[] iArr = this.f298972b;
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i16, iArr) ? iArr[0] : i17;
    }
}
