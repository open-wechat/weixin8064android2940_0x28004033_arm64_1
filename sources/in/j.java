package in;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes7.dex */
public final class j extends m2 {

    /* renamed from: d */
    public final /* synthetic */ hl.c0 f271165d;

    public j(hl.c0 c0Var) {
        this.f271165d = c0Var;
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
            outRect.left = s65.x.a(this.f271165d.a().getContext(), 8.0f);
        }
    }
}
