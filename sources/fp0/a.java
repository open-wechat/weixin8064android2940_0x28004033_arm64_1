package fp0;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes3.dex */
public final class a extends m2 {

    /* renamed from: d */
    public final int f232518d;

    /* renamed from: e */
    public final int f232519e;

    public a(int i16, int i17) {
        this.f232518d = i16;
        this.f232519e = i17;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iT0 = parent.t0(view);
        int i16 = this.f232518d;
        int i17 = this.f232519e;
        if (iT0 == 0) {
            outRect.left = i16;
        } else {
            outRect.left = i17;
        }
        if (iT0 == state.b() - 1) {
            outRect.right = i16;
        } else {
            outRect.right = i17;
        }
    }
}
