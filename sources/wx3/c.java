package wx3;

import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes13.dex */
public abstract class c extends b {

    /* renamed from: c, reason: collision with root package name */
    public final int[] f417960c;

    /* renamed from: d, reason: collision with root package name */
    public final int f417961d;

    /* renamed from: e, reason: collision with root package name */
    public final int f417962e;

    /* renamed from: f, reason: collision with root package name */
    public final int f417963f;

    /* renamed from: g, reason: collision with root package name */
    public final int f417964g;

    /* renamed from: h, reason: collision with root package name */
    public final int f417965h;

    /* renamed from: i, reason: collision with root package name */
    public final int f417966i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ GLTextureView f417967j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(GLTextureView gLTextureView, int i16, int i17, int i18, int i19, int i26, int i27) {
        super(gLTextureView, new int[]{12324, i16, 12323, i17, 12322, i18, 12321, i19, 12325, i26, 12326, i27, 12344});
        this.f417967j = gLTextureView;
        this.f417960c = new int[1];
        this.f417961d = i16;
        this.f417962e = i17;
        this.f417963f = i18;
        this.f417964g = i19;
        this.f417965h = i26;
        this.f417966i = i27;
    }

    public final int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("findConfigAttrib", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$ComponentSizeChooser");
        int[] iArr = this.f417960c;
        if (!egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i16, iArr)) {
            SnsMethodCalculate.markEndTimeMs("findConfigAttrib", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$ComponentSizeChooser");
            return i17;
        }
        int i18 = iArr[0];
        SnsMethodCalculate.markEndTimeMs("findConfigAttrib", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$ComponentSizeChooser");
        return i18;
    }
}
