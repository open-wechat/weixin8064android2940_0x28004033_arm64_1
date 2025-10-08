package xj3;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t1;
import androidx.recyclerview.widget.v1;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class f extends v1 {

    /* renamed from: f, reason: collision with root package name */
    public t1 f424284f;

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public int[] c(RecyclerView.LayoutManager layoutManager, View targetView) {
        o.g(layoutManager, "layoutManager");
        o.g(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.getF116385r()) {
            t1 s1Var = this.f424284f;
            if (s1Var == null) {
                s1Var = new s1(layoutManager);
                this.f424284f = s1Var;
            }
            iArr[1] = s1Var.e(targetView) - s1Var.k();
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public View f(RecyclerView.LayoutManager layoutManager) {
        o.g(layoutManager, "layoutManager");
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return super.f(layoutManager);
        }
        int iT = ((LinearLayoutManager) layoutManager).t();
        if (iT == -1) {
            return null;
        }
        return layoutManager.findViewByPosition(iT);
    }
}
