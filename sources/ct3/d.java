package ct3;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes4.dex */
public final class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205905d;

    public d(AdHalfScreenPageUI adHalfScreenPageUI) {
        this.f205905d = adHalfScreenPageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1$onWholeScreen$1");
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = AdHalfScreenPageUI.S;
        SnsMethodCalculate.markStartTimeMs("access$showMoreOptionMenu", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205905d;
        adHalfScreenPageUI.getClass();
        SnsMethodCalculate.markStartTimeMs("showMoreOptionMenu", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        adHalfScreenPageUI.Y6();
        i1 i1Var = new i1((Context) adHalfScreenPageUI, 1, false);
        adHalfScreenPageUI.R = i1Var;
        i1Var.f198461i = new n(adHalfScreenPageUI);
        i1Var.O1 = true;
        i1Var.f198469q = new o(adHalfScreenPageUI);
        i1Var.u();
        SnsMethodCalculate.markEndTimeMs("showMoreOptionMenu", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        SnsMethodCalculate.markEndTimeMs("access$showMoreOptionMenu", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$configHalfScreenContainer$1$onWholeScreen$1");
        return true;
    }
}
