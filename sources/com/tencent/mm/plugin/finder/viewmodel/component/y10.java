package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.ic2;

/* loaded from: classes2.dex */
public final class y10 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f128349d;

    public y10(t40 t40Var) {
        this.f128349d = t40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$canPostButRevingUi$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f128349d;
        ic2 ic2Var = t40Var.f127840e;
        if (ic2Var != null) {
            bv4.m mVarC = bv4.n0.c(pp2.f5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            if (pp2.f5.ca((pp2.f5) mVarC, t40Var.getActivity(), null, null, null, 12, null)) {
                j42.e.b(ic2Var, t40Var.getActivity(), t40Var.f127839d);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$canPostButRevingUi$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
