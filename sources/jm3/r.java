package jm3;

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

/* loaded from: classes2.dex */
public final class r extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f281337d;

    /* renamed from: e, reason: collision with root package name */
    public final int f281338e;

    /* renamed from: f, reason: collision with root package name */
    public final int f281339f;

    public r(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Paint paint = new Paint();
        this.f281337d = paint;
        this.f281338e = (int) context.getResources().getDimension(R.dimen.f36457bh);
        this.f281339f = (int) context.getResources().getDimension(R.dimen.f36468bp);
        paint.setAntiAlias(true);
        paint.setColor(is4.a.d(context, R.color.FG_3));
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        outRect.bottom = this.f281338e;
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas c16, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int childCount = parent.getChildCount() - 1;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = parent.getChildAt(i16);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin;
            int i17 = this.f281338e + bottom;
            c16.drawRect(childAt.getLeft() + this.f281339f, bottom, (childAt.getWidth() + r4) - r5, i17, this.f281337d);
        }
    }
}
