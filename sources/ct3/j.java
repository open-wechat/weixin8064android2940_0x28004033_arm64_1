package ct3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205917d;

    public j(AdHalfScreenPageUI adHalfScreenPageUI) {
        this.f205917d = adHalfScreenPageUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$findViews$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/ui/activity/AdHalfScreenPageUI$findViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AdHalfScreenPageUI.K6(this.f205917d);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/ui/activity/AdHalfScreenPageUI$findViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$findViews$1");
    }
}
