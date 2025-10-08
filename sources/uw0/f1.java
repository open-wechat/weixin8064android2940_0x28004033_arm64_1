package uw0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class f1 extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f376315d;

    public f1(p1 p1Var) {
        is4.a.b(a3.f181960a, 40);
        Paint paint = new Paint();
        this.f376315d = paint;
        paint.setColor(p1Var.f376352d.getResources().getColor(R.color.f35723k0));
        paint.setStyle(Paint.Style.FILL);
        paint.setFlags(1);
        paint.setStrokeWidth(2);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        if (parent.t0(view) == 0) {
            outRect.set(0, 2, 0, 2);
        } else {
            outRect.set(0, 0, 0, 2);
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        float paddingLeft = parent.getPaddingLeft();
        float width = parent.getWidth() - parent.getPaddingRight();
        int childCount = parent.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            ViewGroup.LayoutParams layoutParams = parent.getChildAt(i16).getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
            float f16 = 2;
            float bottom = r0.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + f16;
            Paint paint = this.f376315d;
            if (i16 == 0) {
                float top = (r0.getTop() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin) - f16;
                c16.drawLine(paddingLeft, top, width, top, paint);
            }
            c16.drawLine(paddingLeft, bottom, width, bottom, paint);
        }
    }
}
