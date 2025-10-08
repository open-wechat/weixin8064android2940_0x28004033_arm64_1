package com.tencent.mm.voipmp.support.history;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class h extends m2 {

    /* renamed from: d */
    public final Paint f200418d;

    /* renamed from: e */
    public final int f200419e;

    /* renamed from: f */
    public final int f200420f;

    public h(Context context) {
        o.g(context, "context");
        Paint paint = new Paint();
        this.f200418d = paint;
        this.f200419e = (int) context.getResources().getDimension(R.dimen.bg);
        this.f200420f = (int) context.getResources().getDimension(R.dimen.dp);
        paint.setAntiAlias(true);
        paint.setColor(is4.a.d(context, R.color.FG_3));
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        super.e(outRect, view, parent, state);
        outRect.bottom = this.f200419e;
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas c16, RecyclerView parent, e3 state) {
        o.g(c16, "c");
        o.g(parent, "parent");
        o.g(state, "state");
        int childCount = parent.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = parent.getChildAt(i16);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin;
            int i17 = this.f200419e + bottom;
            c16.drawRect(childAt.getLeft() + this.f200420f, bottom, (childAt.getWidth() + r4) - r5, i17, this.f200418d);
        }
    }
}
