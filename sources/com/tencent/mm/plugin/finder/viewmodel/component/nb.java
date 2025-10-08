package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public final class nb extends androidx.recyclerview.widget.l1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f127185n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f127186o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f127187p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb(int i16, int i17, int i18, Activity activity) {
        super(activity);
        this.f127185n = i16;
        this.f127186o = i17;
        this.f127187p = i18;
    }

    @Override // androidx.recyclerview.widget.l1
    public int i(View view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        RecyclerView.LayoutManager layoutManager = this.f7686c;
        if (layoutManager == null || !layoutManager.getF116385r()) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        int decoratedTop = layoutManager.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
        int decoratedBottom = (layoutManager.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - decoratedTop;
        int iCeil = (int) Math.ceil(((this.f127185n - this.f127186o) + 1) / 3.0f);
        int i17 = decoratedBottom * iCeil;
        int height = (layoutManager.getHeight() - layoutManager.getPaddingBottom()) - layoutManager.getPaddingTop();
        if (i17 > height / 2) {
            iCeil = (int) Math.ceil((height / 2.0f) / decoratedBottom);
        }
        return (height - (decoratedTop + (iCeil * decoratedBottom))) + this.f127187p;
    }

    @Override // androidx.recyclerview.widget.l1
    public int m() {
        return 1;
    }
}
