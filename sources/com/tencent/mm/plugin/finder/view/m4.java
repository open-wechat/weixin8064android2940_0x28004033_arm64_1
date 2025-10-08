package com.tencent.mm.plugin.finder.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class m4 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f124606d;

    public m4(int i16) {
        this.f124606d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        oh5.l lVar;
        oh5.l lVar2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        androidx.recyclerview.widget.c2 adapter = parent.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        boolean z16 = view.getResources().getConfiguration().getLayoutDirection() == 1;
        int i16 = this.f124606d;
        int iB = fi5.d.b(i16 * 1.6f);
        int i17 = i16 / 2;
        if (itemCount == 1) {
            lVar = new oh5.l(Integer.valueOf(iB), Integer.valueOf(iB));
        } else {
            if (iT0 == 0) {
                if (z16) {
                    numValueOf3 = Integer.valueOf(i17);
                    numValueOf4 = Integer.valueOf(iB);
                } else {
                    numValueOf3 = Integer.valueOf(iB);
                    numValueOf4 = Integer.valueOf(i17);
                }
                lVar2 = new oh5.l(numValueOf3, numValueOf4);
            } else if (iT0 == itemCount - 1) {
                if (z16) {
                    numValueOf = Integer.valueOf(iB);
                    numValueOf2 = Integer.valueOf(i17);
                } else {
                    numValueOf = Integer.valueOf(i17);
                    numValueOf2 = Integer.valueOf(iB);
                }
                lVar2 = new oh5.l(numValueOf, numValueOf2);
            } else {
                lVar = new oh5.l(Integer.valueOf(i17), Integer.valueOf(i17));
            }
            lVar = lVar2;
        }
        outRect.set(((Number) lVar.f319907d).intValue(), 0, ((Number) lVar.f319908e).intValue(), 0);
    }
}
