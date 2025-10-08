package nc1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardShowFrag;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.lb;
import wq4.ys5;

/* loaded from: classes8.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ys5 f309820d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandIDCardShowFrag f309821e;

    public f(AppBrandIDCardShowFrag appBrandIDCardShowFrag, ys5 ys5Var) {
        this.f309821e = appBrandIDCardShowFrag;
        this.f309820d = ys5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.AppBrandIDCardShowFrag", "urlJump click", null);
        m0 m0Var = this.f309821e.f84290d;
        if (m0Var != null) {
            String str = ((lb) this.f309820d.f415498r.get(0)).f403924e;
            m2.j("MicroMsg.AppBrandIDCardUI", "urlJump click", null);
            AppBrandIDCardUI.K6(((c0) m0Var).f309813a, str);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardShowFrag$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
