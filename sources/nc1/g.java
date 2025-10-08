package nc1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardShowFrag;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.lb;
import wq4.ys5;

/* loaded from: classes8.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ys5 f309823d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandIDCardShowFrag f309824e;

    public g(AppBrandIDCardShowFrag appBrandIDCardShowFrag, ys5 ys5Var) {
        this.f309824e = appBrandIDCardShowFrag;
        this.f309823d = ys5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m0 m0Var = this.f309824e.f84290d;
        if (m0Var != null) {
            String str = ((lb) this.f309823d.f415498r.get(1)).f403924e;
            c0 c0Var = (c0) m0Var;
            c0Var.getClass();
            m2.j("MicroMsg.AppBrandIDCardUI", "url2Jump click", null);
            AppBrandIDCardUI.K6(c0Var.f309813a, str);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
