package lb1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f297080d;

    public a(f fVar) {
        this.f297080d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/phonenumber/BasePhoneNumberManageDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f297080d;
        c cVar = fVar.f297131v;
        if (cVar != null) {
            c.a(cVar, 2, false, 2, null);
        }
        wd1.g2 g2Var = fVar.f297130u;
        if (g2Var != null) {
            g2Var.c(fVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/phonenumber/BasePhoneNumberManageDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
