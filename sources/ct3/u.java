package ct3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.u7;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DynamicCanvasPageUI f205936d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(DynamicCanvasPageUI dynamicCanvasPageUI) {
        super(0);
        this.f205936d = dynamicCanvasPageUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI$parseData$5");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI$parseData$5");
        DynamicCanvasPageUI dynamicCanvasPageUI = this.f205936d;
        m2.e("SnsAd.DynamicCanvas", "the vangogh is abused, dynamicCanvasInfo is ".concat(dynamicCanvasPageUI.v4().D()), null);
        u7.g(dynamicCanvasPageUI, dynamicCanvasPageUI.getString(R.string.j5t));
        dynamicCanvasPageUI.finish();
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI$parseData$5");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI$parseData$5");
        return f0Var;
    }
}
