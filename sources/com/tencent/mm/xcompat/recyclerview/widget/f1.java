package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public class f1 implements h2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f201140a;

    public f1(g1 g1Var) {
        this.f201140a = g1Var;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.h2
    public int a() {
        return this.f201140a.n();
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.h2
    public int b() {
        g1 g1Var = this.f201140a;
        return g1Var.f201155m - g1Var.k();
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.h2
    public int c(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        g1 g1Var = this.f201140a;
        g1Var.getClass();
        return (view.getTop() - g1Var.q(view)) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.h2
    public int d(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        g1 g1Var = this.f201140a;
        g1Var.getClass();
        return view.getBottom() + g1Var.f(view) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.h2
    public View getChildAt(int i16) {
        return this.f201140a.g(i16);
    }
}
