package pr3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f330248d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(m0 m0Var) {
        super(0);
        this.f330248d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adHalfScreenMultipleMaterialHelper$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adHalfScreenMultipleMaterialHelper$2");
        SnsMethodCalculate.markStartTimeMs("access$getViewPagerContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        m0 m0Var = this.f330248d;
        FrameLayout frameLayoutM = m0Var.m();
        SnsMethodCalculate.markEndTimeMs("access$getViewPagerContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        mt3.y yVarA = m0.a(m0Var);
        SnsMethodCalculate.markStartTimeMs("access$getContentSizeAttr$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        ct3.a aVar = m0Var.f330307c;
        SnsMethodCalculate.markEndTimeMs("access$getContentSizeAttr$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        z zVar = new z(frameLayoutM, yVarA, aVar);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adHalfScreenMultipleMaterialHelper$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adHalfScreenMultipleMaterialHelper$2");
        return zVar;
    }
}
