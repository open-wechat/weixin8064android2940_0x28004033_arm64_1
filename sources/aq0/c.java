package aq0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import ph5.n0;

/* loaded from: classes6.dex */
public final class c extends m2 {

    /* renamed from: d */
    public final Paint f8684d;

    public c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Paint paint = new Paint();
        paint.setColor(js4.m.a(context).getColor(R.color.ac9, null));
        paint.setStyle(Paint.Style.FILL);
        this.f8684d = paint;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        c2 adapter = parent.getAdapter();
        i iVar = adapter instanceof i ? (i) adapter : null;
        if (iVar == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iW = ((LinearLayoutManager) layoutManager).w();
        RecyclerView.LayoutManager layoutManager2 = parent.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iY = ((LinearLayoutManager) layoutManager2).y();
        if (parent.getChildCount() == 0 || iW > iY) {
            return;
        }
        while (true) {
            gp0.n nVar = (gp0.n) n0.Y(iVar.f347609d, iW);
            boolean z16 = false;
            if (nVar != null && !nVar.f255130e) {
                z16 = true;
            }
            if (!z16) {
                h3 h3VarO0 = parent.o0(iW);
                kotlin.jvm.internal.o.e(h3VarO0, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.adapter.SegmentAdapter.Holder");
                View itemView = ((h) h3VarO0).itemView;
                kotlin.jvm.internal.o.f(itemView, "itemView");
                float bottom = itemView.getBottom();
                float left = (itemView.getLeft() + itemView.getRight()) / 2.0f;
                float f16 = 2;
                c16.drawOval(new RectF(left - ((int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * f16)), ((int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * 4)) + bottom, left + ((int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * f16)), bottom + ((int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * 8))), this.f8684d);
            }
            if (iW == iY) {
                return;
            } else {
                iW++;
            }
        }
    }
}
