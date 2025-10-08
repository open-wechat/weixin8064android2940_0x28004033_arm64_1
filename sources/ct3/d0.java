package ct3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.u7;

/* loaded from: classes4.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HalfScreenVangoghPageUI f205906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(HalfScreenVangoghPageUI halfScreenVangoghPageUI) {
        super(0);
        this.f205906d = halfScreenVangoghPageUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$doAntiAbuseJudgementAfterOpen$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$doAntiAbuseJudgementAfterOpen$1");
        HalfScreenVangoghPageUI halfScreenVangoghPageUI = this.f205906d;
        m2.e("SnsAd.HalfScreenVangogh", "the half vangogh is abused, dynamicCanvasInfo is ".concat(halfScreenVangoghPageUI.v4().D()), null);
        u7.g(halfScreenVangoghPageUI, halfScreenVangoghPageUI.getString(R.string.j5t));
        HalfScreenVangoghPageUI.L6(halfScreenVangoghPageUI);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$doAntiAbuseJudgementAfterOpen$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$doAntiAbuseJudgementAfterOpen$1");
        return f0Var;
    }
}
