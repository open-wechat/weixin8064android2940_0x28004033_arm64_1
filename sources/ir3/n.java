package ir3;

import android.widget.ScrollView;
import com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AdFinderOpenAppHalfScreenHelper f272205d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AdFinderOpenAppHalfScreenHelper adFinderOpenAppHalfScreenHelper) {
        super(0);
        this.f272205d = adFinderOpenAppHalfScreenHelper;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper$showOpenAppHalfScreen$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper$showOpenAppHalfScreen$1");
        SnsMethodCalculate.markStartTimeMs("access$getMScrollContainer", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        ScrollView scrollViewP = this.f272205d.p();
        SnsMethodCalculate.markEndTimeMs("access$getMScrollContainer", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper");
        Boolean boolValueOf = Boolean.valueOf(scrollViewP.getScrollY() == 0);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper$showOpenAppHalfScreen$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper$showOpenAppHalfScreen$1");
        return boolValueOf;
    }
}
