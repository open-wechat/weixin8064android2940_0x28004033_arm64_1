package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class aq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430247d;

    public aq(er erVar) {
        this.f430247d = erVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$initFestivalSnsTips$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        er.R3(this.f430247d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$initFestivalSnsTips$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
