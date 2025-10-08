package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z30 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f128448d;

    public z30(t40 t40Var) {
        this.f128448d = t40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$normalOrAbNomalUi$4$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f128448d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(t40Var.getActivity());
        r1Var.t("");
        r1Var.g(t40Var.getActivity().getString(R.string.chn));
        r1Var.m(R.string.chl);
        r1Var.a(true);
        r1Var.l(null);
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$normalOrAbNomalUi$4$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
