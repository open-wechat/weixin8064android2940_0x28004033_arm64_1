package com.tencent.mm.plugin.mv.ui.view;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes9.dex */
public class r extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f143110d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f143111e;

    /* renamed from: f, reason: collision with root package name */
    public final int f143112f;

    /* renamed from: g, reason: collision with root package name */
    public final int f143113g;

    public r(int i16, int i17, int i18, boolean z16, q qVar) {
        this.f143112f = i16;
        this.f143111e = z16;
        this.f143113g = i17;
        this.f143110d = new ColorDrawable(i18);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        int iH = h(recyclerView);
        int itemCount = recyclerView.getAdapter().getItemCount();
        int iB = ((RecyclerView.LayoutParams) view.getLayoutParams()).b();
        if (iB < 0) {
            return;
        }
        int i16 = iB % iH;
        int i17 = this.f143113g;
        int i18 = (i16 * i17) / iH;
        int i19 = i17 - (((i16 + 1) * i17) / iH);
        boolean zI = i(recyclerView, iB, iH, itemCount);
        int i26 = this.f143112f;
        if (zI && !this.f143111e) {
            i26 = 0;
        }
        rect.set(i18, 0, i19, i26);
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        Drawable drawable;
        int i16;
        int childCount = recyclerView.getChildCount();
        int i17 = 0;
        while (true) {
            drawable = this.f143110d;
            i16 = this.f143112f;
            if (i17 >= childCount) {
                break;
            }
            View childAt = recyclerView.getChildAt(i17);
            if (!i(recyclerView, i17, h(recyclerView), childCount) || this.f143111e) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                drawable.setBounds(left, bottom, right, i16 + bottom);
                drawable.draw(canvas);
            }
            i17++;
        }
        int childCount2 = recyclerView.getChildCount();
        for (int i18 = 0; i18 < childCount2; i18++) {
            View childAt2 = recyclerView.getChildAt(i18);
            if ((recyclerView.v0(childAt2).getAdapterPosition() + 1) % h(recyclerView) != 0) {
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) childAt2.getLayoutParams();
                int top = childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                int bottom2 = childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i16;
                int right2 = childAt2.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                int i19 = this.f143113g;
                int i26 = right2 + i19;
                if (i18 == childCount2 - 1) {
                    i26 -= i19;
                }
                drawable.setBounds(right2, top, i26, bottom2);
                drawable.draw(canvas);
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

    public final boolean i(RecyclerView recyclerView, int i16, int i17, int i18) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            int i19 = i18 % i17;
            if (i19 == 0) {
                if (i16 < i18 - i17) {
                    return false;
                }
            } else if (i16 < i18 - i19) {
                return false;
            }
            return true;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            if (((StaggeredGridLayoutManager) layoutManager).f7606h == 1) {
                int i26 = i18 % i17;
                if (i26 == 0) {
                    if (i16 < i18 - i17) {
                        return false;
                    }
                } else if (i16 < i18 - i26) {
                    return false;
                }
                return true;
            }
            if ((i16 + 1) % i17 == 0) {
                return true;
            }
        }
        return false;
    }
}
