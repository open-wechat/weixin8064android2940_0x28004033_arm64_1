package ns3;

import android.hardware.SensorManager;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import us4.m;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final b f314053a;

    /* renamed from: b, reason: collision with root package name */
    public final Reference f314054b;

    /* renamed from: c, reason: collision with root package name */
    public PanoramaContainerView f314055c;

    public f(AppCompatActivity c16, b data) {
        o.g(c16, "c");
        o.g(data, "data");
        this.f314053a = data;
        this.f314054b = new WeakReference(c16);
    }

    public final void a(View view) {
        PanoramaContainerView panoramaContainerView;
        SnsMethodCalculate.markStartTimeMs("setupView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
        view.setTag(R.id.kov, this);
        if (view instanceof PanoramaContainerView) {
            PanoramaContainerView panoramaContainerView2 = (PanoramaContainerView) view;
            b bVar = this.f314053a;
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getViewPortWidth", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            SnsMethodCalculate.markEndTimeMs("getViewPortWidth", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            SnsMethodCalculate.markStartTimeMs("getViewPortHeight", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            SnsMethodCalculate.markEndTimeMs("getViewPortHeight", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            SnsMethodCalculate.markStartTimeMs("setViewPortSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
            panoramaContainerView2.f153314h = bVar.f314044c;
            panoramaContainerView2.f153313g = bVar.f314045d;
            SnsMethodCalculate.markEndTimeMs("setViewPortSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
            panoramaContainerView2.setShouldResponseTouchEvent(false);
            this.f314055c = panoramaContainerView2;
            SnsMethodCalculate.markStartTimeMs("getImageUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            SnsMethodCalculate.markEndTimeMs("getImageUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            SnsMethodCalculate.markStartTimeMs("setImageViewRes", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
            AppCompatActivity appCompatActivity = (AppCompatActivity) this.f314054b.get();
            if (appCompatActivity == null || (panoramaContainerView = this.f314055c) == null) {
                SnsMethodCalculate.markEndTimeMs("setImageViewRes", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
            } else {
                x0 x0VarB = m.b(appCompatActivity);
                o0 o0Var = p1.f293214a;
                ((b3) l.d(x0VarB, b0.f293133a.plus(new c(p0.f293213d)), null, new d(this, panoramaContainerView, bVar.f314042a, null), 2, null)).N(new e(panoramaContainerView));
                SnsMethodCalculate.markEndTimeMs("setImageViewRes", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
            }
        }
        SnsMethodCalculate.markEndTimeMs("setupView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("unregister", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
        PanoramaContainerView panoramaContainerView = this.f314055c;
        if (panoramaContainerView == null) {
            SnsMethodCalculate.markEndTimeMs("unregister", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("unregisterSensor", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        SensorManager sensorManager = panoramaContainerView.f153315i;
        if (sensorManager != null && panoramaContainerView.f153316m) {
            m2.j("SnsAd.PanoramaView", "it is going to unregister sensor", null);
            sensorManager.unregisterListener(panoramaContainerView);
            panoramaContainerView.f153316m = false;
        }
        SnsMethodCalculate.markEndTimeMs("unregisterSensor", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        SnsMethodCalculate.markEndTimeMs("unregister", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
    }
}
