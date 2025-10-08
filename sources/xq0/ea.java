package xq0;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public final class ea extends androidx.recyclerview.widget.m1 {

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f426340f;

    /* renamed from: g, reason: collision with root package name */
    public androidx.recyclerview.widget.t1 f426341g;

    /* renamed from: h, reason: collision with root package name */
    public androidx.recyclerview.widget.t1 f426342h;

    @Override // androidx.recyclerview.widget.o3
    public void b(RecyclerView recyclerView) {
        super.b(recyclerView);
        this.f426340f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.o3
    public androidx.recyclerview.widget.d3 d(RecyclerView.LayoutManager layoutManager) {
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        if (!(layoutManager instanceof androidx.recyclerview.widget.c3)) {
            return null;
        }
        RecyclerView recyclerView = this.f426340f;
        return new da(this, recyclerView != null ? recyclerView.getContext() : null);
    }

    @Override // androidx.recyclerview.widget.m1, androidx.recyclerview.widget.o3
    public View f(RecyclerView.LayoutManager layoutManager) {
        androidx.recyclerview.widget.t1 s1Var;
        View view;
        int top;
        int measuredHeight;
        if (layoutManager == null) {
            return null;
        }
        if (layoutManager.getF92972n()) {
            s1Var = this.f426342h;
            if (s1Var == null || s1Var.f7911a != layoutManager) {
                s1Var = new androidx.recyclerview.widget.r1(layoutManager);
                this.f426342h = s1Var;
            }
        } else {
            s1Var = this.f426341g;
            if (s1Var == null || s1Var.f7911a != layoutManager) {
                s1Var = new androidx.recyclerview.widget.s1(layoutManager);
                this.f426341g = s1Var;
            }
        }
        int childCount = layoutManager.getChildCount();
        if (childCount == 0) {
            view = null;
        } else {
            int iK = layoutManager.getClipToPadding() ? s1Var.k() + (s1Var.l() / 2) : s1Var.f() / 2;
            int i16 = Integer.MAX_VALUE;
            view = null;
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = layoutManager.getChildAt(i17);
                if (childAt != null) {
                    if (layoutManager.getF92972n()) {
                        top = childAt.getLeft();
                        measuredHeight = childAt.getMeasuredWidth() / 2;
                    } else {
                        top = childAt.getTop();
                        measuredHeight = childAt.getMeasuredHeight() / 2;
                    }
                    int iAbs = Math.abs((top + measuredHeight) - iK);
                    if (iAbs < i16) {
                        view = childAt;
                        i16 = iAbs;
                    }
                }
            }
        }
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? (RecyclerView.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.a();
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.m1, androidx.recyclerview.widget.o3
    public int g(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        return super.g(layoutManager, i16, i17);
    }
}
