package ct3;

import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes4.dex */
public final class g implements rs3.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205912a;

    public g(AdHalfScreenPageUI adHalfScreenPageUI) {
        this.f205912a = adHalfScreenPageUI;
    }

    public void a(rs3.p gestureEvent) {
        SnsMethodCalculate.markStartTimeMs("containerDoGesture", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$3");
        kotlin.jvm.internal.o.g(gestureEvent, "gestureEvent");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205912a;
        if (adHalfScreenPageUI.isSupportNavigationSwipeBack()) {
            if (gestureEvent == rs3.p.f349232f) {
                SwipeBackLayout swipeBackLayout = adHalfScreenPageUI.getSwipeBackLayout();
                if (swipeBackLayout != null) {
                    swipeBackLayout.setEnableGesture(true);
                }
            } else {
                SwipeBackLayout swipeBackLayout2 = adHalfScreenPageUI.getSwipeBackLayout();
                if (swipeBackLayout2 != null) {
                    swipeBackLayout2.setEnableGesture(false);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("containerDoGesture", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$3");
    }
}
