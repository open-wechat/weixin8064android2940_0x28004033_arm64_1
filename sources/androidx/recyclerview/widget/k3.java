package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public abstract class k3 {
    public static int a(e3 e3Var, t1 t1Var, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z16) {
        if (layoutManager.getChildCount() == 0 || e3Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z16) {
            return Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1;
        }
        return Math.min(t1Var.l(), t1Var.b(view2) - t1Var.e(view));
    }

    public static int b(e3 e3Var, t1 t1Var, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z16, boolean z17) {
        if (layoutManager.getChildCount() == 0 || e3Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z17 ? Math.max(0, (e3Var.b() - Math.max(layoutManager.getPosition(view), layoutManager.getPosition(view2))) - 1) : Math.max(0, Math.min(layoutManager.getPosition(view), layoutManager.getPosition(view2)));
        if (z16) {
            return Math.round((iMax * (Math.abs(t1Var.b(view2) - t1Var.e(view)) / (Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1))) + (t1Var.k() - t1Var.e(view)));
        }
        return iMax;
    }

    public static int c(e3 e3Var, t1 t1Var, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z16) {
        if (layoutManager.getChildCount() == 0 || e3Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z16) {
            return e3Var.b();
        }
        return (int) (((t1Var.b(view2) - t1Var.e(view)) / (Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1)) * e3Var.b());
    }
}
