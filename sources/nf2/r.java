package nf2;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes2.dex */
public final class r extends m2 {

    /* renamed from: d */
    public final Drawable f310889d;

    /* renamed from: e */
    public final int[] f310890e;

    public r(Drawable divider, int[] padding, int i16) {
        kotlin.jvm.internal.o.g(divider, "divider");
        kotlin.jvm.internal.o.g(padding, "padding");
        this.f310889d = divider;
        this.f310890e = padding;
        divider.setBounds(0, 0, 0, i16);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        if (parent.u0(view) == 0) {
            return;
        }
        h3 h3VarV0 = parent.v0(view);
        Integer numValueOf = h3VarV0 != null ? Integer.valueOf(h3VarV0.getItemViewType()) : null;
        if (numValueOf != null && numValueOf.intValue() == -17) {
            return;
        }
        outRect.set(0, this.f310889d.getBounds().height(), 0, 0);
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int childCount = parent.getChildCount();
        for (int i16 = 1; i16 < childCount; i16++) {
            View childAt = parent.getChildAt(i16);
            h3 h3VarV0 = parent.v0(childAt);
            Integer numValueOf = h3VarV0 != null ? Integer.valueOf(h3VarV0.getItemViewType()) : null;
            if (numValueOf == null || numValueOf.intValue() != -17) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                int[] iArr = this.f310890e;
                int i17 = left + iArr[0];
                int right = (childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin) - iArr[2];
                int top = childAt.getTop();
                Drawable drawable = this.f310889d;
                drawable.setBounds(i17, (top - drawable.getBounds().height()) + iArr[1], right, childAt.getTop() - iArr[3]);
                drawable.draw(c16);
            }
        }
    }
}
