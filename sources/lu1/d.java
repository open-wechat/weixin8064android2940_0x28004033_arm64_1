package lu1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t1;
import androidx.recyclerview.widget.v1;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d extends v1 {

    /* renamed from: f */
    public boolean f300588f;

    /* renamed from: g */
    public int f300589g = -1;

    /* renamed from: h */
    public t1 f300590h;

    /* renamed from: i */
    public t1 f300591i;

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public int[] c(RecyclerView.LayoutManager layoutManager, View targetView) {
        o.g(layoutManager, "layoutManager");
        o.g(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.getF92972n()) {
            if (this.f300590h == null) {
                this.f300590h = new r1(layoutManager);
            }
            t1 t1Var = this.f300590h;
            iArr[0] = t1Var == null ? 0 : t1Var.e(targetView) - this.f300589g;
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.getF116385r()) {
            if (this.f300591i == null) {
                this.f300591i = new s1(layoutManager);
            }
            t1 t1Var2 = this.f300591i;
            iArr[1] = t1Var2 != null ? t1Var2.e(targetView) - this.f300589g : 0;
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public int g(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        int position;
        o.g(layoutManager, "layoutManager");
        if (layoutManager.getItemCount() == 0) {
            return -1;
        }
        if (this.f300590h == null) {
            this.f300590h = new r1(layoutManager);
        }
        t1 t1Var = this.f300590h;
        if (t1Var == null) {
            return -1;
        }
        int childCount = layoutManager.getChildCount();
        int itemCount = 0;
        View view = null;
        if (childCount != 0) {
            int i18 = Integer.MAX_VALUE;
            for (int i19 = 0; i19 < childCount; i19++) {
                View childAt = layoutManager.getChildAt(i19);
                int iE = t1Var.e(childAt);
                if (iE < i18) {
                    view = childAt;
                    i18 = iE;
                }
            }
        }
        if (view == null || (position = layoutManager.getPosition(view)) == -1) {
            return -1;
        }
        if (!(!layoutManager.getF92972n() ? i17 <= 0 : i16 <= 0)) {
            itemCount = position;
        } else if (position != layoutManager.getItemCount() - 1) {
            itemCount = position + 1;
        } else if (!this.f300588f) {
            itemCount = layoutManager.getItemCount() - 1;
        }
        View viewF = f(layoutManager);
        if (viewF != null) {
            layoutManager.getPosition(viewF);
        }
        return itemCount;
    }
}
