package ws3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import f50.j;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import v63.d;

/* loaded from: classes4.dex */
public class c implements j {

    /* renamed from: e, reason: collision with root package name */
    public String f416938e;

    /* renamed from: f, reason: collision with root package name */
    public d f416939f;

    /* renamed from: d, reason: collision with root package name */
    public final Map f416937d = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public volatile int f416940g = 0;

    public c(a aVar) {
    }

    public static c a() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        c cVar = b.f416936a;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager$ScreenSwitchManagerHolder");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager$ScreenSwitchManagerHolder");
        c cVar2 = b.f416936a;
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        return cVar2;
    }

    @Override // f50.j
    public void onOrientationChange(int i16) {
        SnsMethodCalculate.markStartTimeMs("onOrientationChange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        if (i16 == 0) {
            this.f416940g = 0;
        } else if (i16 == 270) {
            this.f416940g = 90;
        } else if (i16 == 90) {
            this.f416940g = -90;
        } else if (i16 == 180) {
            this.f416940g = 180;
        } else {
            this.f416940g = -1;
        }
        if (x8.K0(this.f416938e)) {
            m2.j("ScreenSwitchManager", "componentId is null", null);
            SnsMethodCalculate.markEndTimeMs("onOrientationChange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
            return;
        }
        WeakReference weakReference = (WeakReference) ((HashMap) this.f416937d).get(this.f416938e);
        if (weakReference == null) {
            m2.j("ScreenSwitchManager", "mViewRef is null", null);
            SnsMethodCalculate.markEndTimeMs("onOrientationChange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        } else {
            View view = (View) weakReference.get();
            if (view instanceof AdLandingGeneralVideoWrapper) {
                ((AdLandingGeneralVideoWrapper) view).v(this.f416940g);
            }
            SnsMethodCalculate.markEndTimeMs("onOrientationChange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        }
    }
}
