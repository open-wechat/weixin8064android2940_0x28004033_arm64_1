package ke1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f288807d;

    public o(v vVar) {
        this.f288807d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/picker/AppBrandPickerBottomPanelBase$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f288807d;
        com.tencent.mm.plugin.appbrand.jsapi.picker.f fVar = vVar.f288810d;
        if (fVar != null) {
            fVar.stopSmoothScrollingAndCalibrateSelectedData();
            vVar.c(true, vVar.f288810d.currentValue());
        } else {
            vVar.c(true, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/picker/AppBrandPickerBottomPanelBase$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
