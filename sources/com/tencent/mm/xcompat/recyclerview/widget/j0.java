package com.tencent.mm.xcompat.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public class j0 extends k0 {
    public j0(g1 g1Var) {
        super(g1Var, null);
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int a(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        g1 g1Var = this.f201180a;
        g1Var.getClass();
        return view.getBottom() + g1Var.f(view) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int b(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        this.f201180a.getClass();
        Rect rect = ((RecyclerView.LayoutParams) view.getLayoutParams()).f201048b;
        return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int c(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        this.f201180a.getClass();
        Rect rect = ((RecyclerView.LayoutParams) view.getLayoutParams()).f201048b;
        return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int d(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        g1 g1Var = this.f201180a;
        g1Var.getClass();
        return (view.getTop() - g1Var.q(view)) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int e() {
        return this.f201180a.f201155m;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int f() {
        g1 g1Var = this.f201180a;
        return g1Var.f201155m - g1Var.k();
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int g() {
        return this.f201180a.k();
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int h() {
        return this.f201180a.f201153k;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int i() {
        return this.f201180a.n();
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int j() {
        g1 g1Var = this.f201180a;
        return (g1Var.f201155m - g1Var.n()) - g1Var.k();
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int k(View view) {
        g1 g1Var = this.f201180a;
        Rect rect = this.f201182c;
        g1Var.r(view, true, rect);
        return rect.bottom;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public int l(View view) {
        g1 g1Var = this.f201180a;
        Rect rect = this.f201182c;
        g1Var.r(view, true, rect);
        return rect.top;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k0
    public void m(int i16) {
        RecyclerView recyclerView = this.f201180a.f201144b;
        if (recyclerView != null) {
            int iE = recyclerView.f201017i.e();
            for (int i17 = 0; i17 < iE; i17++) {
                recyclerView.f201017i.d(i17).offsetTopAndBottom(i16);
            }
        }
    }
}
