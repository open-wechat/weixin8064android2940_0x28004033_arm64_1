package com.tencent.mm.plugin.finder.search;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class b4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j4 f118200d;

    /* renamed from: e */
    public final /* synthetic */ b5 f118201e;

    public b4(j4 j4Var, b5 b5Var) {
        this.f118200d = j4Var;
        this.f118201e = b5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f118200d.f118295c;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        h4 h4Var = h4.f118275a;
        h4.f118276b.getList(0).clear();
        h4Var.a();
        ((rd5.t0) rd5.t0.f344539d).g(g4.f118264d);
        b5 b5Var = this.f118201e;
        if (b5Var != null) {
            b5Var.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
