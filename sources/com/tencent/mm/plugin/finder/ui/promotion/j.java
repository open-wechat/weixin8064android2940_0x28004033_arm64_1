package com.tencent.mm.plugin.finder.ui.promotion;

import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;

/* loaded from: classes9.dex */
public final class j implements androidx.core.widget.o {

    /* renamed from: a */
    public final /* synthetic */ t f121942a;

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f121943b;

    public j(t tVar, ViewGroup viewGroup) {
        this.f121942a = tVar;
        this.f121943b = viewGroup;
    }

    @Override // androidx.core.widget.o
    public final void a(NestedScrollView v16, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(v16, "v");
        t tVar = this.f121942a;
        ViewGroup.LayoutParams layoutParams = tVar.getRecyclerView().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i26 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        ViewGroup viewGroup = this.f121943b;
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i27 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        if (i17 < (((v16.getChildAt(0).getMeasuredHeight() - v16.getMeasuredHeight()) - viewGroup.getMeasuredHeight()) - i26) - (i27 + ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin)) {
            tVar.f121975v = false;
        } else {
            tVar.f121975v = true;
            t.C3(tVar);
        }
    }
}
