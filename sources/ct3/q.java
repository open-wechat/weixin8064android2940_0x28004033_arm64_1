package ct3;

import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.HalfScreenScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205927d;

    public q(AdHalfScreenPageUI adHalfScreenPageUI) {
        this.f205927d = adHalfScreenPageUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayEnterAnimation$2");
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutQ6 = AdHalfScreenPageUI.Q6(this.f205927d);
        if (halfScreenScrollableFrameLayoutQ6 != null) {
            halfScreenScrollableFrameLayoutQ6.l(AdHalfScreenPageUI.O6(r2).c());
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayEnterAnimation$2");
    }
}
