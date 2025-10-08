package ib1;

import android.view.View;
import java.util.ArrayList;
import wd1.g2;

/* loaded from: classes8.dex */
public final class h1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f269115d;

    public h1(l1 l1Var) {
        this.f269115d = l1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/permission/ThreeStateAuthorizePromptPresenterView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l1 l1Var = this.f269115d;
        kb1.y yVar = l1Var.D;
        l1Var.E.getClass();
        kb1.y.b(yVar, 2, ph5.c0.d("scope.bluetooth"), 0, false, 12, null);
        g2 g2Var = l1Var.f390714w;
        if (g2Var != null) {
            g2Var.c(l1Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/permission/ThreeStateAuthorizePromptPresenterView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
