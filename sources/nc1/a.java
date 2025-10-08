package nc1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardShowFrag;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandIDCardShowFrag f309808d;

    public a(AppBrandIDCardShowFrag appBrandIDCardShowFrag) {
        this.f309808d = appBrandIDCardShowFrag;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m0 m0Var = this.f309808d.f84290d;
        if (m0Var != null) {
            int i16 = AppBrandIDCardUI.D;
            ((c0) m0Var).f309813a.L6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
