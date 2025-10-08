package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class i7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f95515d;

    public i7(q7 q7Var) {
        this.f95515d = q7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavTopFilter$initInputPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q7 q7Var = this.f95515d;
        View view2 = q7Var.f95681h;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter$initInputPanel$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavTopFilter$initInputPanel$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = q7Var.f95675b;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter$initInputPanel$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/fav/ui/FavTopFilter$initInputPanel$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        q7Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[showSoftInput]", null);
        q7Var.f95687n.toggleSoftInput(0, 2);
        q7Var.f95680g.q();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[mRlSearchClick], context.currentFocus = " + q7Var.f95674a + ".currentFocus", null);
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavTopFilter$initInputPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
