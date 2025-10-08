package ct3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class n implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205921d;

    public n(AdHalfScreenPageUI adHalfScreenPageUI) {
        this.f205921d = adHalfScreenPageUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$showMoreOptionMenu$1");
        g4Var.g(1, this.f205921d.getString(R.string.j8s), 0);
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$showMoreOptionMenu$1");
    }
}
