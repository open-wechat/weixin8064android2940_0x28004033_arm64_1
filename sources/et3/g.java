package et3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.HalfScreenScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f223912d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar) {
        super(0);
        this.f223912d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomContainer$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomContainer$2");
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayout = (HalfScreenScrollableFrameLayout) this.f223912d.C3().findViewById(R.id.au4);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomContainer$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomContainer$2");
        return halfScreenScrollableFrameLayout;
    }
}
