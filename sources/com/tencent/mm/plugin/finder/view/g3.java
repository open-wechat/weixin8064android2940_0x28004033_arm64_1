package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f124226d;

    public g3(FinderCollapsibleTextView finderCollapsibleTextView) {
        this.f124226d = finderCollapsibleTextView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderCollapsibleTextView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i3 i3Var = FinderCollapsibleTextView.f123105x;
        FinderCollapsibleTextView finderCollapsibleTextView = this.f124226d;
        finderCollapsibleTextView.f();
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        Context context = finderCollapsibleTextView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f3Var.He(context, false, 1, finderCollapsibleTextView.isCollapse, finderCollapsibleTextView.isTopicExpand);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderCollapsibleTextView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
