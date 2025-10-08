package jm3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class t extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f281344d;

    /* renamed from: e, reason: collision with root package name */
    public final int f281345e;

    /* renamed from: f, reason: collision with root package name */
    public final ColorDrawable f281346f;

    public t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f281344d = (int) context.getResources().getDimension(R.dimen.f36506cn);
        int dimension = (int) context.getResources().getDimension(R.dimen.f36457bh);
        this.f281345e = dimension;
        ColorDrawable colorDrawable = new ColorDrawable(is4.a.d(context, R.color.f35332c));
        this.f281346f = colorDrawable;
        colorDrawable.setBounds(0, 0, 0, dimension);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        outRect.left = 0;
        outRect.right = 0;
        outRect.top = 0;
        outRect.bottom = this.f281345e;
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int childCount = parent.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = parent.getChildAt(i16);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
            int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
            int i17 = this.f281344d + left;
            ColorDrawable colorDrawable = this.f281346f;
            colorDrawable.setBounds(left, bottom, i17, colorDrawable.getBounds().height() + bottom);
            colorDrawable.draw(c16);
        }
    }
}
