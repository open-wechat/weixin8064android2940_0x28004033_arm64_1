package od4;

import com.tencent.mm.plugin.voip.video.GLTextureView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes11.dex */
public abstract class f extends e {

    /* renamed from: c, reason: collision with root package name */
    public final int[] f318785c;

    /* renamed from: d, reason: collision with root package name */
    public final int f318786d;

    /* renamed from: e, reason: collision with root package name */
    public final int f318787e;

    /* renamed from: f, reason: collision with root package name */
    public final int f318788f;

    /* renamed from: g, reason: collision with root package name */
    public final int f318789g;

    /* renamed from: h, reason: collision with root package name */
    public final int f318790h;

    /* renamed from: i, reason: collision with root package name */
    public final int f318791i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ GLTextureView f318792j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(GLTextureView gLTextureView, int i16, int i17, int i18, int i19, int i26, int i27) {
        super(gLTextureView, new int[]{12324, i16, 12323, i17, 12322, i18, 12321, i19, 12325, i26, 12326, i27, 12344});
        this.f318792j = gLTextureView;
        this.f318785c = new int[1];
        this.f318786d = i16;
        this.f318787e = i17;
        this.f318788f = i18;
        this.f318789g = i19;
        this.f318790h = i26;
        this.f318791i = i27;
    }

    public final int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i16, int i17) {
        int[] iArr = this.f318785c;
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i16, iArr) ? iArr[0] : i17;
    }
}
