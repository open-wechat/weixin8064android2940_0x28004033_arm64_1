package rs3;

import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class w extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ ScrollableFrameLayout f349239d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ScrollableFrameLayout scrollableFrameLayout) {
        super(3);
        this.f349239d = scrollableFrameLayout;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$showWithAnimation$1");
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).floatValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$showWithAnimation$1");
        kotlin.jvm.internal.o.g((o) obj, "<anonymous parameter 0>");
        ScrollableFrameLayout.c(this.f349239d, o.f349227f, iIntValue);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$showWithAnimation$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$showWithAnimation$1");
        return f0Var;
    }
}
