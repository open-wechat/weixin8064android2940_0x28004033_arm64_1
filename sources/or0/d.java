package or0;

import android.content.Context;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b3;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t1;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d extends l1 {

    /* renamed from: n, reason: collision with root package name */
    public final int f321466n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, int i16) {
        super(context);
        o.g(context, "context");
        this.f321466n = i16;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View targetView, e3 state, b3 action) {
        int iE;
        o.g(targetView, "targetView");
        o.g(state, "state");
        o.g(action, "action");
        RecyclerView.LayoutManager layoutManager = this.f7686c;
        if (layoutManager == null) {
            return;
        }
        t1 s1Var = layoutManager.getF116385r() ? new s1(layoutManager) : layoutManager.getF92972n() ? new r1(layoutManager) : null;
        if (s1Var == null) {
            iE = 0;
        } else {
            iE = (s1Var.e(targetView) + (s1Var.c(targetView) / 2)) - (layoutManager.getClipToPadding() ? s1Var.k() + (s1Var.l() / 2) : s1Var.f() / 2);
        }
        int i16 = this.f321466n;
        int iMax = i16 <= 0 ? 1 : Math.max(k(iE), i16);
        boolean f116385r = layoutManager.getF116385r();
        DecelerateInterpolator decelerateInterpolator = this.f7821i;
        if (f116385r) {
            action.b(0, iE, iMax, decelerateInterpolator);
        } else {
            action.b(iE, 0, iMax, decelerateInterpolator);
        }
    }
}
