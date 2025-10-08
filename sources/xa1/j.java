package xa1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.HybridOpenMaterialView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HybridOpenMaterialView f421823d;

    public j(HybridOpenMaterialView hybridOpenMaterialView) {
        this.f421823d = hybridOpenMaterialView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/openmaterial/ui/hybrid/HybridOpenMaterialView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        HybridOpenMaterialView hybridOpenMaterialView = this.f421823d;
        if (hybridOpenMaterialView.f81238n) {
            hybridOpenMaterialView.hide();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/openmaterial/ui/hybrid/HybridOpenMaterialView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
