package pr3;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final s f330365d = new s();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewParent parent;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter$instantiateItem$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/helper/halfscreen/AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter$instantiateItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ViewParent parent2 = view.getParent();
        ViewParent parent3 = (parent2 == null || (parent = parent2.getParent()) == null) ? null : parent.getParent();
        FrameLayout frameLayout = parent3 instanceof FrameLayout ? (FrameLayout) parent3 : null;
        if (frameLayout != null) {
            frameLayout.performClick();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/helper/halfscreen/AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter$instantiateItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper$TurnPagerAdapter$instantiateItem$1");
    }
}
