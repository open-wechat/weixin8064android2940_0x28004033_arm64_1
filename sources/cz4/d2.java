package cz4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class d2 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final int f207088d;

    /* renamed from: e */
    public final Paint f207089e = new Paint(1);

    public d2(g2 g2Var) {
        this.f207088d = (int) g2Var.getActivity().getResources().getDimension(R.dimen.j);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        int i16 = this.f207088d;
        outRect.set(i16, i16, i16, i16);
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        Paint paint = this.f207089e;
        paint.setColor(-2434342);
        paint.setStrokeWidth(1.0f);
        paint.setStyle(Paint.Style.FILL);
        int childCount = parent.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = parent.getChildAt(i16);
            int i17 = this.f207088d;
            if (i16 == 1 || i16 == 4 || i16 == 7) {
                c16.drawLine(childAt.getLeft() - i17, childAt.getTop(), childAt.getLeft() - i17, childAt.getBottom(), paint);
                c16.drawLine(childAt.getRight() + i17, childAt.getTop(), childAt.getRight() + i17, childAt.getBottom(), paint);
            } else if (i16 == 10) {
                c16.drawLine(childAt.getLeft() - i17, childAt.getTop(), childAt.getLeft() - i17, childAt.getBottom(), paint);
            }
        }
    }
}
