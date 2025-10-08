package oz2;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b5 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final Paint f323278d;

    /* renamed from: e */
    public final int f323279e;

    /* renamed from: f */
    public final /* synthetic */ i5 f323280f;

    public b5(i5 i5Var) {
        this.f323280f = i5Var;
        Paint paint = new Paint();
        this.f323278d = paint;
        this.f323279e = 1;
        paint.setColor(is4.a.d(i5Var.getContext(), R.color.BW_0_Alpha_0_1));
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int childCount = parent.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            if (parent.t0(parent.getChildAt(i16)) != (parent.getAdapter() != null ? r4.getItemCount() : 0) - 1) {
                c16.drawRect(parent.getPaddingLeft() + is4.a.h(this.f323280f.getContext(), R.dimen.dp), r2.getBottom() - this.f323279e, parent.getWidth() - parent.getPaddingRight(), r2.getBottom(), this.f323278d);
            }
        }
    }
}
