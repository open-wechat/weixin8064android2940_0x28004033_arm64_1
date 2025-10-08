package qu1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class h extends m2 {

    /* renamed from: d */
    public final int f340202d;

    /* renamed from: e */
    public final Rect f340203e;

    /* renamed from: f */
    public final Paint f340204f;

    /* renamed from: g */
    public final float f340205g;

    public h(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f340202d = i16;
        this.f340203e = new Rect();
        Paint paint = new Paint();
        this.f340204f = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(context.getResources().getColor(R.color.vn));
        this.f340205g = is4.a.b(context, 64);
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas canvas, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        canvas.save();
        int childCount = parent.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = parent.getChildAt(i16);
            h3 h3VarV0 = parent.v0(childAt);
            int adapterPosition = h3VarV0.getAdapterPosition();
            RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
            kotlin.jvm.internal.o.d(layoutManager);
            Rect rect = this.f340203e;
            layoutManager.getDecoratedBoundsWithMargins(childAt, rect);
            int iRound = rect.bottom + Math.round(childAt.getTranslationY());
            int i17 = rect.top;
            childAt.getTranslationY();
            Paint paint = this.f340204f;
            paint.getStrokeWidth();
            c2 adapter = parent.getAdapter();
            if (adapter == null) {
                return;
            }
            boolean z16 = adapterPosition == (adapter.getItemCount() - 1) - this.f340202d;
            if (h3VarV0 instanceof o) {
                if (z16) {
                    float f16 = iRound;
                    canvas.drawLine(0.0f, f16, rect.width(), f16, paint);
                } else {
                    float f17 = iRound;
                    canvas.drawLine(this.f340205g, f17, rect.width(), f17, paint);
                }
            }
        }
        canvas.restore();
    }
}
