package com.tencent.mm.plugin.finder.search;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class d5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l5 f118220d;

    public d5(l5 l5Var) {
        this.f118220d = l5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l5 l5Var = this.f118220d;
        View view2 = l5Var.f118333g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        j5 j5Var = j5.f118298a;
        j5.f118299b.getList(0).clear();
        j5Var.a();
        ((rd5.t0) rd5.t0.f344539d).g(i5.f118287d);
        l5Var.f118330d.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
