package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class z30 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ul0 f109213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v40 f109214e;

    public z30(ul0 ul0Var, v40 v40Var) {
        this.f109213d = ul0Var;
        this.f109214e = v40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ul0 ul0Var = this.f109213d;
        View viewFindViewById = ul0Var.getView().findViewById(ul0Var.m0());
        View viewFindViewById2 = ul0Var.getView().findViewById(ul0Var.b0());
        v40 v40Var = this.f109214e;
        int iH = (v40Var.A.x / 2) - is4.a.h(v40Var.f3734d.getContext(), R.dimen.f36484c3);
        int iH2 = is4.a.h(v40Var.f3734d.getContext(), R.dimen.ajz);
        if (iH2 <= iH) {
            iH = iH2;
        }
        if (viewFindViewById == null || viewFindViewById2 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.width = iH;
        }
        int iH3 = is4.a.h(v40Var.f3734d.getContext(), R.dimen.f36490c9);
        ViewGroup viewGroup = v40Var.f3734d;
        int iH4 = is4.a.h(viewGroup.getContext(), R.dimen.f36466bo);
        int iH5 = is4.a.h(viewGroup.getContext(), R.dimen.f36539dj);
        if (marginLayoutParams2 != null) {
            if (marginLayoutParams2 instanceof LinearLayout.LayoutParams) {
                marginLayoutParams2.setMargins(iH3, marginLayoutParams2.topMargin, 0, 0);
            } else {
                marginLayoutParams2.setMargins(0, marginLayoutParams2.topMargin, iH5, 0);
            }
            viewFindViewById2.setLayoutParams(marginLayoutParams2);
            viewFindViewById2.invalidate();
        }
        int i16 = ((h62.h) v40Var.P0(h62.h.class)).f259272g;
        if (i16 > 0) {
            iH4 = i16 + com.tencent.mm.ui.lk.a(viewFindViewById.getContext(), 28) + com.tencent.mm.ui.lk.a(viewFindViewById.getContext(), 4);
        }
        if (marginLayoutParams != null) {
            int width = (viewGroup.getWidth() - iH) - iH4;
            if (width < 0) {
                width = 0;
            }
            marginLayoutParams.setMargins(width, 0, marginLayoutParams.getMarginEnd(), 0);
        }
        viewFindViewById.setLayoutParams(marginLayoutParams);
        viewFindViewById.invalidate();
    }
}
