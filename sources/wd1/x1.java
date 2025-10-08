package wd1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class x1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z1 f390773d;

    public x1(z1 z1Var) {
        this.f390773d = z1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/DialogExplainDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z1 z1Var = this.f390773d;
        g2 g2Var = z1Var.f390784g;
        if (g2Var != null) {
            g2Var.c(z1Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/DialogExplainDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
