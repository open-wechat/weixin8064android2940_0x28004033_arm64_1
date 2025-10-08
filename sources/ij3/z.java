package ij3;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import androidx.recyclerview.widget.t0;

/* loaded from: classes9.dex */
public final class z extends m2 {

    /* renamed from: d */
    public final int f270527d;

    /* renamed from: e */
    public final int f270528e;

    /* renamed from: f */
    public final boolean f270529f;

    /* renamed from: g */
    public final Drawable f270530g;

    public z(int i16, int i17, int i18, boolean z16, kotlin.jvm.internal.i iVar) {
        this.f270527d = i16;
        this.f270528e = i17;
        this.f270529f = z16;
        this.f270530g = new ColorDrawable(i18);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iH = h(parent);
        c2 adapter = parent.getAdapter();
        kotlin.jvm.internal.o.d(adapter);
        int itemCount = adapter.getItemCount();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        int iB = ((RecyclerView.LayoutParams) layoutParams).b();
        if (iB < 0) {
            return;
        }
        int i18 = iB % iH;
        int i19 = this.f270528e;
        int i26 = (i18 * i19) / iH;
        boolean z16 = true;
        int i27 = i19 - (((i18 + 1) * i19) / iH);
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (!(layoutManager instanceof GridLayoutManager) ? !(layoutManager instanceof StaggeredGridLayoutManager) || (((StaggeredGridLayoutManager) layoutManager).f7606h != 1 ? (iB + 1) % iH != 0 : (i16 = itemCount % iH) != 0 ? iB < itemCount - i16 : iB < itemCount - iH) : (i17 = itemCount % iH) != 0 ? iB < itemCount - i17 : iB < itemCount - iH) {
            z16 = false;
        }
        outRect.set(i26, 0, i27, (!z16 || this.f270529f) ? this.f270527d : 0);
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas c16, RecyclerView parent, e3 state) {
        boolean z16;
        Drawable drawable;
        int i16;
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int childCount = parent.getChildCount();
        int i17 = 0;
        while (true) {
            z16 = this.f270529f;
            drawable = this.f270530g;
            i16 = this.f270527d;
            if (i17 >= childCount) {
                break;
            }
            View childAt = parent.getChildAt(i17);
            if (i17 != childCount - 1 || z16) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                drawable.setBounds(left, bottom, right, i16 + bottom);
                drawable.draw(c16);
            }
            i17++;
        }
        int childCount2 = parent.getChildCount();
        for (int i18 = 0; i18 < childCount2; i18++) {
            if (i18 != childCount2 - 1 || z16) {
                View childAt2 = parent.getChildAt(i18);
                int iH = h(parent);
                GridLayoutManager gridLayoutManager = (GridLayoutManager) parent.getLayoutManager();
                t0 t0Var = gridLayoutManager != null ? gridLayoutManager.B : null;
                if (((t0Var != null ? t0Var.b(parent.v0(childAt2).getAdapterPosition(), h(parent)) : 0) + (t0Var != null ? t0Var.c(parent.v0(childAt2).getAdapterPosition()) : 0)) % iH != 0) {
                    ViewGroup.LayoutParams layoutParams3 = childAt2.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    RecyclerView.LayoutParams layoutParams4 = (RecyclerView.LayoutParams) layoutParams3;
                    int top = childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                    int bottom2 = childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin + i16;
                    int right2 = childAt2.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin;
                    drawable.setBounds(right2 - this.f270528e, top, right2, bottom2);
                    drawable.draw(c16);
                }
            }
        }
    }

    public final int h(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).f7537w;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).f7602d;
        }
        return -1;
    }
}
