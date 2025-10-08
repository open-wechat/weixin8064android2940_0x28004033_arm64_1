package oa3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f317524d;

    /* renamed from: e, reason: collision with root package name */
    public final float f317525e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f317526f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f317527g;

    public f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f317524d = context;
        Paint paint = new Paint(1);
        this.f317526f = paint;
        this.f317527g = new ArrayList();
        paint.setColor(context.getResources().getColor(R.color.BW_100_Alpha_0_3));
        paint.setTextSize(is4.a.b(context, 10));
        this.f317525e = paint.measureText("00:00");
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas c16, RecyclerView parent, e3 state) {
        int i16;
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int childCount = parent.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = parent.getChildAt(i17);
            int iT0 = parent.t0(childAt);
            float bottom = childAt.getBottom();
            Paint paint = this.f317526f;
            float f16 = bottom - paint.getFontMetrics().descent;
            int left = childAt.getLeft();
            int right = childAt.getRight();
            float f17 = left;
            float f18 = this.f317525e;
            float f19 = 2;
            float f26 = (-f18) / f19;
            ArrayList arrayList = this.f317527g;
            if (f17 > f26) {
                c16.drawText((String) arrayList.get(iT0), f17 - (f18 / f19), f16, paint);
            }
            if (i17 == childCount - 1 && (i16 = iT0 + 1) < arrayList.size()) {
                float f27 = right;
                if (f27 < parent.getWidth() + (f18 / f19)) {
                    c16.drawText((String) arrayList.get(i16), f27 - (f18 / f19), f16 - paint.getFontMetrics().descent, paint);
                }
            }
        }
    }
}
