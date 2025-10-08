package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/luckymoney/ui/HorizontalLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class HorizontalLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public int f137253v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f137254w;

    public HorizontalLayoutManager(Context context) {
        super(context);
        Q(0);
        setItemPrefetchEnabled(true);
        this.f7557u = 4;
        this.f137254w = true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int G(androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(state, "state");
        int i16 = this.f137253v;
        return i16 > 0 ? i16 : super.G(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void P(int i16, int i17) {
        super.P(i16, i17);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollHorizontally */
    public boolean getF92972n() {
        if (this.f137254w) {
            return true;
        }
        return super.getF92972n();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(androidx.recyclerview.widget.w2 w2Var, androidx.recyclerview.widget.e3 e3Var) {
        super.onLayoutChildren(w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i16) {
        super.onScrollStateChanged(i16);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, androidx.recyclerview.widget.w2 w2Var, androidx.recyclerview.widget.e3 e3Var) {
        return super.scrollHorizontallyBy(i16, w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        super.scrollToPosition(i16);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, androidx.recyclerview.widget.w2 w2Var, androidx.recyclerview.widget.e3 e3Var) {
        return super.scrollVerticallyBy(i16, w2Var, e3Var);
    }
}
