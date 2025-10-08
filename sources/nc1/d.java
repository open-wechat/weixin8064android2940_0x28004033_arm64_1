package nc1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardShowFrag;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.ys5;

/* loaded from: classes8.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ys5 f309814d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandIDCardShowFrag f309815e;

    public d(AppBrandIDCardShowFrag appBrandIDCardShowFrag, ys5 ys5Var) {
        this.f309815e = appBrandIDCardShowFrag;
        this.f309814d = ys5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m0 m0Var = this.f309815e.f84290d;
        if (m0Var != null) {
            String str = this.f309814d.f415497q.f403924e;
            c0 c0Var = (c0) m0Var;
            c0Var.getClass();
            m2.j("MicroMsg.AppBrandIDCardUI", "protocalUrl click", null);
            AppBrandIDCardUI.K6(c0Var.f309813a, str);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
