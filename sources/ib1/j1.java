package ib1;

import android.view.View;
import java.util.ArrayList;
import wd1.g2;

/* loaded from: classes8.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f269125d;

    public j1(l1 l1Var) {
        this.f269125d = l1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/permission/ThreeStateAuthorizePromptPresenterView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l1 l1Var = this.f269125d;
        if (!l1Var.e()) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/permission/ThreeStateAuthorizePromptPresenterView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        kb1.y yVar = l1Var.D;
        String str = ((kb1.u) l1Var.E).f288092a;
        kotlin.jvm.internal.o.d(str);
        yVar.a(1, ph5.c0.d(str), 0, l1Var.f390712u.c());
        g2 g2Var = l1Var.f390714w;
        if (g2Var != null) {
            g2Var.c(l1Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/permission/ThreeStateAuthorizePromptPresenterView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
