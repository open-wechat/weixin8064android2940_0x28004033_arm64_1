package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class pj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTagView f124804d;

    public pj(FinderTagView finderTagView) {
        this.f124804d = finderTagView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderTagView$genItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        jj jjVar = FinderTagView.f123659w;
        Object tag = view.getTag(-1);
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) tag).booleanValue();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        Object tag2 = view.getTag(-2);
        kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type kotlin.Int");
        f0Var.f292775d = ((Integer) tag2).intValue();
        FinderTagView finderTagView = this.f124804d;
        int size = finderTagView.getAllAddViews().size();
        for (int i16 = 0; i16 < size; i16++) {
            if (i16 == f0Var.f292775d) {
                View view2 = finderTagView.getAllAddViews().get(i16);
                kotlin.jvm.internal.o.f(view2, "get(...)");
                finderTagView.c(true, view2, -1);
            } else {
                View view3 = finderTagView.getAllAddViews().get(i16);
                kotlin.jvm.internal.o.f(view3, "get(...)");
                finderTagView.c(false, view3, -1);
            }
        }
        if (!zBooleanValue) {
            new com.tencent.mm.sdk.platformtools.q3().postUI(new oj(finderTagView, f0Var));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderTagView$genItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
