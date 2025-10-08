package pr3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f330265d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(m0 m0Var) {
        super(0);
        this.f330265d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adLandingGeneralVideoWrapper$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adLandingGeneralVideoWrapper$2");
        View viewB = m0.b(this.f330265d);
        AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper = viewB != null ? (AdLandingGeneralVideoWrapper) viewB.findViewById(R.id.qr9) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adLandingGeneralVideoWrapper$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adLandingGeneralVideoWrapper$2");
        return adLandingGeneralVideoWrapper;
    }
}
