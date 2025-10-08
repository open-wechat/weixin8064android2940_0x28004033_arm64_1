package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class oz extends androidx.recyclerview.widget.v1 {

    /* renamed from: f */
    public androidx.recyclerview.widget.t1 f127330f;

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public int[] c(RecyclerView.LayoutManager layoutManager, View targetView) {
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        kotlin.jvm.internal.o.g(targetView, "targetView");
        if (this.f127330f == null) {
            this.f127330f = new androidx.recyclerview.widget.r1(layoutManager);
        }
        androidx.recyclerview.widget.t1 t1Var = this.f127330f;
        kotlin.jvm.internal.o.d(t1Var);
        return new int[]{t1Var.e(targetView) - targetView.getContext().getResources().getDimensionPixelSize(R.dimen.bn), 0};
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public View f(RecyclerView.LayoutManager layoutManager) {
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        if (this.f127330f == null) {
            this.f127330f = new androidx.recyclerview.widget.r1(layoutManager);
        }
        androidx.recyclerview.widget.t1 t1Var = this.f127330f;
        kotlin.jvm.internal.o.d(t1Var);
        int iW = linearLayoutManager.w();
        int iX = linearLayoutManager.x();
        int itemCount = linearLayoutManager.getItemCount() - 1;
        if (iW == -1) {
            return null;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iW);
        return t1Var.b(viewFindViewByPosition) < t1Var.c(viewFindViewByPosition) / 2 ? linearLayoutManager.findViewByPosition(iW + 1) : iX == itemCount ? linearLayoutManager.findViewByPosition(itemCount) : viewFindViewByPosition;
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public int g(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        View viewF = f(layoutManager);
        if (viewF == null) {
            return -1;
        }
        int position = layoutManager.getPosition(viewF);
        if (i16 >= 0) {
            int i18 = position + 1;
            int itemCount = layoutManager.getItemCount() - 1;
            return i18 > itemCount ? itemCount : i18;
        }
        int i19 = position - 1;
        if (i19 < 0) {
            return 0;
        }
        return i19;
    }
}
