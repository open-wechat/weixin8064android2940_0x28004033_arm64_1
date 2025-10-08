package wx3;

import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes13.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public boolean f418012a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f418013b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f418014c;

    /* renamed from: d, reason: collision with root package name */
    public j f418015d;

    public k(a aVar) {
    }

    public synchronized void a(GL10 gl10) {
        SnsMethodCalculate.markStartTimeMs("checkGLDriver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
        if (!this.f418013b) {
            b();
            this.f418014c = gl10.glGetString(7937).startsWith("Q3Dimension MSM7500 ") ? false : true;
            notifyAll();
            this.f418013b = true;
        }
        SnsMethodCalculate.markEndTimeMs("checkGLDriver", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("checkGLESVersion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
        if (!this.f418012a) {
            this.f418012a = true;
        }
        SnsMethodCalculate.markEndTimeMs("checkGLESVersion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
    }

    public synchronized void c(j jVar) {
        SnsMethodCalculate.markStartTimeMs("threadExiting", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
        int i16 = j.f417994x;
        SnsMethodCalculate.markStartTimeMs("access$1202", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        jVar.f417996e = true;
        SnsMethodCalculate.markEndTimeMs("access$1202", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        if (this.f418015d == jVar) {
            this.f418015d = null;
        }
        notifyAll();
        SnsMethodCalculate.markEndTimeMs("threadExiting", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
    }

    public boolean d(j jVar) {
        SnsMethodCalculate.markStartTimeMs("tryAcquireEglContextLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
        j jVar2 = this.f418015d;
        if (jVar2 == jVar || jVar2 == null) {
            this.f418015d = jVar;
            notifyAll();
            SnsMethodCalculate.markEndTimeMs("tryAcquireEglContextLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
            return true;
        }
        b();
        if (this.f418014c) {
            SnsMethodCalculate.markEndTimeMs("tryAcquireEglContextLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
            return true;
        }
        j jVar3 = this.f418015d;
        if (jVar3 != null) {
            jVar3.getClass();
            SnsMethodCalculate.markStartTimeMs("requestReleaseEglContextLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
            jVar3.f418002n = true;
            GLTextureView.a();
            GLTextureView.f156168r.notifyAll();
            SnsMethodCalculate.markEndTimeMs("requestReleaseEglContextLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        }
        SnsMethodCalculate.markEndTimeMs("tryAcquireEglContextLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
        return false;
    }
}
