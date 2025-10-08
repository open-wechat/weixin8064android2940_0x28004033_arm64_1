package lb1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class l3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z3 f297221d;

    public l3(z3 z3Var) {
        this.f297221d = z3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberVerifyCodeDialogNew$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z3 z3Var = this.f297221d;
        z3Var.getClass();
        HashMap map = new HashMap();
        map.put("errMsg", "user cancel");
        f0 f0Var = z3Var.f297339i;
        if (f0Var != null) {
            ((y31.g0) f0Var).a(false, map);
        }
        wd1.g2 g2Var = z3Var.f297340m;
        if (g2Var != null) {
            g2Var.c(z3Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberVerifyCodeDialogNew$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
