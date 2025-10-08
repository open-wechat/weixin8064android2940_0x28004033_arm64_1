package m04;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;

/* loaded from: classes3.dex */
public final class q2 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final Paint f301824d;

    /* renamed from: e */
    public final int f301825e;

    /* renamed from: f */
    public final /* synthetic */ SnsGroupDialog f301826f;

    public q2(SnsGroupDialog snsGroupDialog) {
        this.f301826f = snsGroupDialog;
        Paint paint = new Paint();
        this.f301824d = paint;
        this.f301825e = 1;
        paint.setColor(is4.a.d(snsGroupDialog.getContext(), R.color.BW_0_Alpha_0_1));
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$initContentView$2");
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
                            int bottom = childAt.getBottom() - this.f301825e;
                            androidx.recyclerview.widget.c2 adapter5 = parent.getAdapter();
                            boolean z16 = adapter5 != null && adapter5.getItemViewType(iT0) == 2;
                            SnsGroupDialog snsGroupDialog = this.f301826f;
                            c16.drawRect(parent.getPaddingLeft() + (z16 ? is4.a.h(snsGroupDialog.getContext(), R.dimen.cn) : is4.a.h(snsGroupDialog.getContext(), R.dimen.dp)), bottom, parent.getWidth() - parent.getPaddingRight(), childAt.getBottom(), this.f301824d);
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$initContentView$2");
    }
}
