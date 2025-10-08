package lu1;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class c extends m2 {

    /* renamed from: d */
    public final int f300587d;

    public c(int i16) {
        this.f300587d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iT0 = parent.t0(view);
        c2 adapter = parent.getAdapter();
        int itemCount = (adapter != null ? adapter.getItemCount() : 0) - 1;
        int i16 = this.f300587d;
        if (iT0 == itemCount) {
            outRect.right = i16;
        }
        outRect.left = i16;
    }
}
