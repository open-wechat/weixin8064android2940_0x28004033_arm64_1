package ct3;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205903d;

    public c(AdHalfScreenPageUI adHalfScreenPageUI) {
        this.f205903d = adHalfScreenPageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configActionBar$1");
        kotlin.jvm.internal.o.g(it, "it");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205903d;
        adHalfScreenPageUI.hideVKB();
        int i16 = AdHalfScreenPageUI.S;
        SnsMethodCalculate.markStartTimeMs("access$doExitClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        adHalfScreenPageUI.X6();
        SnsMethodCalculate.markEndTimeMs("access$doExitClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configActionBar$1");
        return true;
    }
}
