package wx3;

import android.os.Handler;
import android.os.Message;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes13.dex */
public class w extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SphereImageView f418040a;

    public w(SphereImageView sphereImageView) {
        this.f418040a = sphereImageView;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        c0 c0Var;
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$1");
        if (message.what == 1) {
            d0 d0Var = (d0) message.obj;
            d0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getSensorY", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$SensorData");
            float f16 = d0Var.f417970b;
            SnsMethodCalculate.markEndTimeMs("getSensorY", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$SensorData");
            SnsMethodCalculate.markStartTimeMs("getSensorX", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$SensorData");
            float f17 = d0Var.f417969a;
            SnsMethodCalculate.markEndTimeMs("getSensorX", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$SensorData");
            int i16 = SphereImageView.f156180p0;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
            SphereImageView sphereImageView = this.f418040a;
            float f18 = sphereImageView.f156183t;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
            float f19 = f16 - f18;
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
            float f26 = sphereImageView.f156185v;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
            float f27 = f17 - f26;
            SphereImageView.g(sphereImageView).f417982l += f27 * 1.5f;
            SphereImageView.g(sphereImageView).f417981k += (1.5f * f19) / 2.0f;
            if (SphereImageView.g(sphereImageView).f417981k < -50.0f) {
                SphereImageView.g(sphereImageView).f417981k = -50.0f;
            } else if (SphereImageView.g(sphereImageView).f417981k > 50.0f) {
                SphereImageView.g(sphereImageView).f417981k = 50.0f;
            }
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
            sphereImageView.f156183t = f16;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
            sphereImageView.f156185v = f17;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
            if (Math.abs(f27) > 0.01f || Math.abs(f19) > 0.01f) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                sphereImageView.d();
                if (Math.abs(f27) > 0.1f || Math.abs(f19) > 0.1f) {
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
                    long j16 = sphereImageView.D;
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
                    if (jCurrentTimeMillis - j16 > 500 && (c0Var = sphereImageView.W) != null) {
                        c0Var.b();
                        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
                        sphereImageView.D = jCurrentTimeMillis;
                        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView");
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$1");
    }
}
