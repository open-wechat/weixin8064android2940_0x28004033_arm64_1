package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public class e1 implements h2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f201128a;

    public e1(g1 g1Var) {
        this.f201128a = g1Var;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.h2
    public int a() {
        return this.f201128a.l();
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.h2
    public int b() {
        g1 g1Var = this.f201128a;
        return g1Var.f201154l - g1Var.m();
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.h2
    public int c(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        g1 g1Var = this.f201128a;
        g1Var.getClass();
        return (view.getLeft() - g1Var.j(view)) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.h2
    public int d(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        g1 g1Var = this.f201128a;
        g1Var.getClass();
        return view.getRight() + g1Var.p(view) + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.h2
    public View getChildAt(int i16) {
        return this.f201128a.g(i16);
    }
}
