package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCreateContactUI f121443d;

    public f4(FinderCreateContactUI finderCreateContactUI) {
        this.f121443d = finderCreateContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderCreateContactUI$updateDistrict$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String string = this.f121443d.getString(R.string.el7);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Xg());
        r1Var.g(string);
        r1Var.m(R.string.l_e);
        r1Var.a(true);
        r1Var.l(xp2.b.f425843a);
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI$updateDistrict$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
