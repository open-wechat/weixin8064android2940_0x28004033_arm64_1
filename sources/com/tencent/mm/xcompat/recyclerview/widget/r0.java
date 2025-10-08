package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;

/* loaded from: classes14.dex */
public class r0 implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f201245a;

    public r0(RecyclerView recyclerView) {
        this.f201245a = recyclerView;
    }

    public int a() {
        return this.f201245a.getChildCount();
    }

    public void b(int i16) {
        RecyclerView recyclerView = this.f201245a;
        View childAt = recyclerView.getChildAt(i16);
        if (childAt != null) {
            recyclerView.q(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i16);
    }
}
