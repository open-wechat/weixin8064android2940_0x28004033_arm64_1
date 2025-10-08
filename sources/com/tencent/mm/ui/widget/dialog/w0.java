package com.tencent.mm.ui.widget.dialog;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes8.dex */
public class w0 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f198643n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ i1 f198644o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(i1 i1Var, Context context, RecyclerView recyclerView) {
        super(context);
        this.f198644o = i1Var;
        this.f198643n = recyclerView;
    }

    @Override // androidx.recyclerview.widget.d3
    public PointF a(int i16) {
        RecyclerView recyclerView = this.f198643n;
        return (recyclerView == null || recyclerView.getLayoutManager() == null || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) ? super.a(i16) : ((LinearLayoutManager) this.f198644o.f198485x1.getLayoutManager()).a(i16);
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        return 1.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.l1
    public int m() {
        return -1;
    }
}
