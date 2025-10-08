package j52;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class e0 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f276975d;

    public e0(v1 v1Var) {
        this.f276975d = v1Var;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        int i16 = iT0 % 4;
        v1 v1Var = this.f276975d;
        if (i16 == 0) {
            outRect.left = ((Number) ((oh5.n) v1Var.f277267y).getValue()).intValue();
            outRect.right = v1.B3(v1Var);
        } else if (i16 != 3) {
            outRect.left = v1.B3(v1Var);
            outRect.right = v1.B3(v1Var);
        } else {
            outRect.left = v1.B3(v1Var);
            outRect.right = ((Number) ((oh5.n) v1Var.f277267y).getValue()).intValue();
        }
        if (iT0 >= 4) {
            outRect.top = ((Number) ((oh5.n) v1Var.A).getValue()).intValue();
        }
    }
}
