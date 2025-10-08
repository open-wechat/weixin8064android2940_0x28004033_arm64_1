package oz2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;

/* loaded from: classes3.dex */
public final class o extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final Paint f323385d;

    /* renamed from: e */
    public final int f323386e;

    /* renamed from: f */
    public final /* synthetic */ AbsLabelUserDialog f323387f;

    public o(AbsLabelUserDialog absLabelUserDialog) {
        this.f323387f = absLabelUserDialog;
        Paint paint = new Paint();
        this.f323385d = paint;
        this.f323386e = 1;
        paint.setColor(is4.a.d(absLabelUserDialog.getContext(), R.color.BW_0_Alpha_0_1));
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int childCount = parent.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = parent.getChildAt(i16);
            int iT0 = parent.t0(childAt);
            androidx.recyclerview.widget.c2 adapter = parent.getAdapter();
            if (!(adapter != null && adapter.getItemViewType(iT0) == 1)) {
                androidx.recyclerview.widget.c2 adapter2 = parent.getAdapter();
                if (!(adapter2 != null && adapter2.getItemViewType(iT0) == 3)) {
                    androidx.recyclerview.widget.c2 adapter3 = parent.getAdapter();
                    if (!(adapter3 != null && adapter3.getItemViewType(iT0) == 4)) {
                        androidx.recyclerview.widget.c2 adapter4 = parent.getAdapter();
                        if (!(adapter4 != null && adapter4.getItemViewType(iT0) == 6)) {
                            int bottom = childAt.getBottom() - this.f323386e;
                            androidx.recyclerview.widget.c2 adapter5 = parent.getAdapter();
                            boolean z16 = adapter5 != null && adapter5.getItemViewType(iT0) == 2;
                            AbsLabelUserDialog absLabelUserDialog = this.f323387f;
                            c16.drawRect(parent.getPaddingLeft() + (z16 ? is4.a.h(absLabelUserDialog.getContext(), R.dimen.cn) : is4.a.h(absLabelUserDialog.getContext(), R.dimen.dp)), bottom, parent.getWidth() - parent.getPaddingRight(), childAt.getBottom(), this.f323385d);
                        }
                    }
                }
            }
        }
    }
}
