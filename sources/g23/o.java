package g23;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes.dex */
public final class o extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f235208d;

    public o(c0 c0Var) {
        this.f235208d = c0Var;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        c2 adapter = parent.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        if (iT0 == -1) {
            return;
        }
        int i16 = itemCount - 1;
        c0 c0Var = this.f235208d;
        if (iT0 == i16) {
            outRect.right = is4.a.b(c0Var.getContext(), 0);
        } else {
            outRect.right = is4.a.b(c0Var.getContext(), 6);
        }
    }
}
