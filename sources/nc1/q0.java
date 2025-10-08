package nc1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardVerifyPwdFrag;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandIDCardVerifyPwdFrag f309867d;

    public q0(AppBrandIDCardVerifyPwdFrag appBrandIDCardVerifyPwdFrag) {
        this.f309867d = appBrandIDCardVerifyPwdFrag;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardVerifyPwdFrag$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandIDCardVerifyPwdFrag appBrandIDCardVerifyPwdFrag = this.f309867d;
        m0 m0Var = appBrandIDCardVerifyPwdFrag.f84324d;
        if (m0Var != null) {
            c0 c0Var = (c0) m0Var;
            c0Var.getClass();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            AppBrandIDCardUI appBrandIDCardUI = c0Var.f309813a;
            g0Var.c(14943, appBrandIDCardUI.f84306f, 6, appBrandIDCardUI.f84313p.f415499s);
        }
        i1 i1Var = new i1((Context) appBrandIDCardVerifyPwdFrag.getContext(), 1, false);
        i1Var.f198461i = new o0(this);
        i1Var.f198469q = new p0(this);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardVerifyPwdFrag$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
