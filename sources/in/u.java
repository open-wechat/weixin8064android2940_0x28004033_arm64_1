package in;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class u extends m2 {

    /* renamed from: f, reason: collision with root package name */
    public static final int f271193f = s65.x.a(a3.f181960a, 20.0f);

    /* renamed from: d, reason: collision with root package name */
    public final Context f271194d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f271195e = oh5.h.a(new t(this));

    public u(Context context) {
        this.f271194d = context;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        if (iT0 <= 0) {
            iT0 = 0;
        }
        if (iT0 > 0) {
            outRect.top = 1;
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        parent.getChildCount();
        Rect rect = new Rect();
        int paddingLeft = parent.getPaddingLeft();
        int i16 = f271193f;
        rect.left = paddingLeft + i16;
        rect.right = (parent.getMeasuredWidth() - parent.getPaddingRight()) - i16;
        int childCount = parent.getChildCount();
        for (int i17 = 1; i17 < childCount; i17++) {
            View childAt = parent.getChildAt(i17);
            if (childAt == null) {
                return;
            }
            int top = childAt.getTop();
            rect.bottom = top;
            rect.top = top - 1;
            canvas.drawRect(rect, (Paint) ((oh5.n) this.f271195e).getValue());
        }
    }
}
