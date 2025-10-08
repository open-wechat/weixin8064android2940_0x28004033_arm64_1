package wd1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f390682d;

    public l(o oVar) {
        this.f390682d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeRequestDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f390682d;
        kb1.y.b(oVar.f390715x, 2, o.b(oVar, false), 0, false, 12, null);
        g2 g2Var = oVar.f390714w;
        if (g2Var != null) {
            g2Var.c(oVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeRequestDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
