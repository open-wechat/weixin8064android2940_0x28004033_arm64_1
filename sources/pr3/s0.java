package pr3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f330366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f330367e;

    public s0(u0 u0Var, Bitmap bitmap) {
        this.f330366d = u0Var;
        this.f330367e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper$setThumb$1$1");
        SnsMethodCalculate.markStartTimeMs("access$getAdLandingGeneralVideoWrapper$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
        AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper = this.f330366d.f330383d;
        SnsMethodCalculate.markEndTimeMs("access$getAdLandingGeneralVideoWrapper$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
        if (adLandingGeneralVideoWrapper != null) {
            adLandingGeneralVideoWrapper.setCover(this.f330367e);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper$setThumb$1$1");
    }
}
