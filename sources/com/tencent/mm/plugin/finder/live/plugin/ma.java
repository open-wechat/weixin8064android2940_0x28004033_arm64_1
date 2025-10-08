package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ma extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma(ViewGroup root, aj0.c statusMonitor) throws Resources.NotFoundException {
        int dimension;
        int iB0;
        float dimension2;
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginEnd((int) root.getContext().getResources().getDimension(R.dimen.f36485c4));
        if (v0()) {
            md2.k4 k4Var = md2.k4.f304092a;
            if (k4Var.z1(root)) {
                iB0 = com.tencent.mm.ui.nk.h(root.getContext());
                dimension2 = root.getContext().getResources().getDimension(R.dimen.f36550dv);
            } else {
                iB0 = k4Var.B0(this);
                dimension2 = root.getContext().getResources().getDimension(R.dimen.f36490c9);
            }
            dimension = iB0 + ((int) dimension2);
        } else {
            dimension = (int) root.getContext().getResources().getDimension(R.dimen.f36506cn);
        }
        marginLayoutParams.setMarginStart(dimension);
        ViewGroup viewGroup = (ViewGroup) root.findViewById(R.id.f41118eo1);
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            ViewGroup.LayoutParams layoutParams2 = childAt != null ? childAt.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null && v0()) {
                marginLayoutParams2.topMargin = 0;
            }
        }
        if (md2.k4.f304092a.z1(viewGroup)) {
            View viewFindViewById = R0().findViewById(R.id.f41114en3);
            ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.topMargin = is4.a.b(viewGroup.getContext(), 36) * (-1);
            }
            viewFindViewById.setOnTouchListener(new la(viewGroup));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }
}
