package ct3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HalfScreenVangoghPageUI f205902d;

    public b0(HalfScreenVangoghPageUI halfScreenVangoghPageUI) {
        this.f205902d = halfScreenVangoghPageUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configQuitButton$1$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/ui/activity/HalfScreenVangoghPageUI$configQuitButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        HalfScreenVangoghPageUI.L6(this.f205902d);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/ui/activity/HalfScreenVangoghPageUI$configQuitButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configQuitButton$1$1");
    }
}
