package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public class v1 extends o3 {

    /* renamed from: d */
    public t1 f7937d;

    /* renamed from: e */
    public t1 f7938e;

    private View j(RecyclerView.LayoutManager layoutManager, t1 t1Var) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iK = layoutManager.getClipToPadding() ? t1Var.k() + (t1Var.l() / 2) : t1Var.f() / 2;
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = layoutManager.getChildAt(i17);
            int iAbs = Math.abs((t1Var.e(childAt) + (t1Var.c(childAt) / 2)) - iK);
            if (iAbs < i16) {
                view = childAt;
                i16 = iAbs;
            }
        }
        return view;
    }

    private t1 l(RecyclerView.LayoutManager layoutManager) {
        t1 t1Var = this.f7938e;
        if (t1Var == null || t1Var.f7911a != layoutManager) {
            this.f7938e = new r1(layoutManager);
        }
        return this.f7938e;
    }

    private t1 m(RecyclerView.LayoutManager layoutManager) {
        t1 t1Var = this.f7937d;
        if (t1Var == null || t1Var.f7911a != layoutManager) {
            this.f7937d = new s1(layoutManager);
        }
        return this.f7937d;
    }

    @Override // androidx.recyclerview.widget.o3
    public int[] c(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.getF92972n()) {
            iArr[0] = i(layoutManager, view, l(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.getF116385r()) {
            iArr[1] = i(layoutManager, view, m(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.o3
    public l1 e(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof c3) {
            return new u1(this, this.f7863a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.o3
    public View f(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.getF116385r()) {
            return j(layoutManager, m(layoutManager));
        }
        if (layoutManager.getF92972n()) {
            return j(layoutManager, l(layoutManager));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.o3
    public int g(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        int position;
        PointF pointFA;
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        View viewK = layoutManager.getF116385r() ? k(layoutManager, m(layoutManager)) : layoutManager.getF92972n() ? k(layoutManager, l(layoutManager)) : null;
        if (viewK == null || (position = layoutManager.getPosition(viewK)) == -1) {
            return -1;
        }
        boolean z16 = false;
        boolean z17 = !layoutManager.getF92972n() ? i17 <= 0 : i16 <= 0;
        if ((layoutManager instanceof c3) && (pointFA = ((c3) layoutManager).a(itemCount - 1)) != null && (pointFA.x < 0.0f || pointFA.y < 0.0f)) {
            z16 = true;
        }
        return z16 ? z17 ? position - 1 : position : z17 ? position + 1 : position;
    }

    public final int i(RecyclerView.LayoutManager layoutManager, View view, t1 t1Var) {
        return (t1Var.e(view) + (t1Var.c(view) / 2)) - (layoutManager.getClipToPadding() ? t1Var.k() + (t1Var.l() / 2) : t1Var.f() / 2);
    }

    public final View k(RecyclerView.LayoutManager layoutManager, t1 t1Var) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = layoutManager.getChildAt(i17);
            int iE = t1Var.e(childAt);
            if (iE < i16) {
                view = childAt;
                i16 = iE;
            }
        }
        return view;
    }
}
