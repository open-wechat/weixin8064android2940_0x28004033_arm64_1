package et3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f223914d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(0);
        this.f223914d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomRoundCornerContainer$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomRoundCornerContainer$2");
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) this.f223914d.C3().findViewById(R.id.qh7);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomRoundCornerContainer$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomRoundCornerContainer$2");
        return roundedCornerFrameLayout;
    }
}
