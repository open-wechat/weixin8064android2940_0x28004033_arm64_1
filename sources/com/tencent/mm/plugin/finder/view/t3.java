package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f125045d;

    public t3(FinderCollapsibleTextView finderCollapsibleTextView) {
        this.f125045d = finderCollapsibleTextView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Exception {
        int iL;
        FinderCollapsibleTextView finderCollapsibleTextView = this.f125045d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderCollapsibleTextView$enableContentTextViewClick$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.neattextview.textview.view.NeatTextView");
        try {
            iL = ((NeatTextView) view).getLayout().l(finderCollapsibleTextView.getLimitLine() - 1);
        } catch (ArrayIndexOutOfBoundsException unused) {
            iL = -1;
        }
        boolean z16 = finderCollapsibleTextView.isCollapse;
        if ((z16 && iL > 0) || !z16) {
            finderCollapsibleTextView.f();
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            Context context = finderCollapsibleTextView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            f3Var.He(context, false, 2, finderCollapsibleTextView.isCollapse, finderCollapsibleTextView.isTopicExpand);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderCollapsibleTextView$enableContentTextViewClick$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
