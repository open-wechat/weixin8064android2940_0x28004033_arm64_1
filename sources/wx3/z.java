package wx3;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f418043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f418044e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SphereImageView f418045f;

    public z(SphereImageView sphereImageView, Bitmap bitmap, String str) {
        this.f418045f = sphereImageView;
        this.f418043d = bitmap;
        this.f418044e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$3");
        StringBuilder sb6 = new StringBuilder("updateImage in GLThread, bmp.w=");
        Bitmap bitmap = this.f418043d;
        sb6.append(bitmap == null ? 0 : bitmap.getWidth());
        sb6.append(", h=");
        sb6.append(bitmap == null ? 0 : bitmap.getHeight());
        m2.j("SphereImageView.SphereView", sb6.toString(), null);
        SphereImageView sphereImageView = this.f418045f;
        e0 e0VarG = SphereImageView.g(sphereImageView);
        e0VarG.getClass();
        SnsMethodCalculate.markStartTimeMs("updateImage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i16 = e0VarG.f417980j;
            if (i16 != 0) {
                GLES20.glDeleteTextures(1, new int[]{i16}, 0);
                m2.j("SphereImageView.SphereRender", "delete old texture", null);
            }
            int iB = f0.b(bitmap);
            m2.j("SphereImageView.SphereRender", "updateImage, oldId=" + e0VarG.f417980j + ", newId=" + iB + ", timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            e0VarG.f417980j = iB;
        } catch (Throwable th6) {
            m2.e("SphereImageView.SphereRender", "updateImage, exp:" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("updateImage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender");
        sphereImageView.d();
        if (sphereImageView.W != null) {
            sphereImageView.f156181J.post(new y(this));
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$3");
    }
}
