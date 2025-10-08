package cc4;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes.dex */
public final class i extends m2 {
    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iB = is4.a.b(parent.getContext(), 8);
        int iT0 = parent.t0(view);
        boolean z16 = true;
        if (iT0 != 0) {
            c2 adapter = parent.getAdapter();
            kotlin.jvm.internal.o.d(adapter);
            if (iT0 != adapter.getItemCount() - 1) {
                z16 = false;
            }
        }
        if (z16) {
            return;
        }
        int i16 = -iB;
        outRect.left = i16;
        outRect.right = i16;
    }
}
