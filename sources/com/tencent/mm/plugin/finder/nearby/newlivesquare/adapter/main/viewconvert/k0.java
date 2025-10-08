package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class k0 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f114835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f114836e;

    public k0(l0 l0Var, ArrayList arrayList) {
        this.f114835d = l0Var;
        this.f114836e = arrayList;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        l0 l0Var = this.f114835d;
        if (iT0 == 0) {
            outRect.left = is4.a.b(l0Var.f114851e, 12);
        } else {
            outRect.left = is4.a.b(l0Var.f114851e, 10);
        }
        if (iT0 == this.f114836e.size() - 1) {
            outRect.right = is4.a.b(l0Var.f114851e, 12);
        }
    }
}
