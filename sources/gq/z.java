package gq;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes10.dex */
public final class z extends m2 {

    /* renamed from: d */
    public final n0 f255294d;

    public z(n0 sizeResolver) {
        kotlin.jvm.internal.o.g(sizeResolver, "sizeResolver");
        this.f255294d = sizeResolver;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        int iT0;
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        c2 adapter = parent.getAdapter();
        if (adapter == null || (iT0 = parent.t0(view)) == -1) {
            return;
        }
        int itemViewType = adapter.getItemViewType(iT0);
        int i16 = this.f255294d.f255238e;
        if (itemViewType == 2) {
            outRect.set(i16, 0, i16, 0);
        }
    }
}
