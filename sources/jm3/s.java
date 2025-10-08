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
public final class s extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f281340d;

    /* renamed from: e, reason: collision with root package name */
    public final int f281341e;

    /* renamed from: f, reason: collision with root package name */
    public final int f281342f;

    /* renamed from: g, reason: collision with root package name */
    public final int f281343g;

    public s(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Paint paint = new Paint();
        this.f281340d = paint;
        this.f281341e = (int) context.getResources().getDimension(R.dimen.f36457bh);
        this.f281342f = (int) context.getResources().getDimension(R.dimen.f36481c1);
        this.f281343g = (int) context.getResources().getDimension(R.dimen.f36518cz);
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
        outRect.bottom = this.f281341e;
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
            c16.drawRect(childAt.getLeft() + this.f281342f, bottom, (childAt.getLeft() + childAt.getWidth()) - this.f281343g, this.f281341e + bottom, this.f281340d);
        }
    }
}
