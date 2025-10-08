package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public class m1 extends o3 {

    /* renamed from: d */
    public t1 f7831d;

    /* renamed from: e */
    public t1 f7832e;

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
    public View f(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.getF116385r()) {
            return k(layoutManager, m(layoutManager));
        }
        if (layoutManager.getF92972n()) {
            return k(layoutManager, l(layoutManager));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.o3
    public int g(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        int itemCount;
        View viewF;
        int position;
        int i18;
        PointF pointFA;
        int iJ;
        int iJ2;
        if (!(layoutManager instanceof c3) || (itemCount = layoutManager.getItemCount()) == 0 || (viewF = f(layoutManager)) == null || (position = layoutManager.getPosition(viewF)) == -1 || (pointFA = ((c3) layoutManager).a(itemCount - 1)) == null) {
            return -1;
        }
        if (layoutManager.getF92972n()) {
            iJ = j(layoutManager, l(layoutManager), i16, 0);
            if (pointFA.x < 0.0f) {
                iJ = -iJ;
            }
        } else {
            iJ = 0;
        }
        if (layoutManager.getF116385r()) {
            iJ2 = j(layoutManager, m(layoutManager), 0, i17);
            if (pointFA.y < 0.0f) {
                iJ2 = -iJ2;
            }
        } else {
            iJ2 = 0;
        }
        if (layoutManager.getF116385r()) {
            iJ = iJ2;
        }
        if (iJ == 0) {
            return -1;
        }
        int i19 = position + iJ;
        int i26 = i19 >= 0 ? i19 : 0;
        return i26 >= itemCount ? i18 : i26;
    }

    public final int i(RecyclerView.LayoutManager layoutManager, View view, t1 t1Var) {
        return (t1Var.e(view) + (t1Var.c(view) / 2)) - (layoutManager.getClipToPadding() ? t1Var.k() + (t1Var.l() / 2) : t1Var.f() / 2);
    }

    public final int j(RecyclerView.LayoutManager layoutManager, t1 t1Var, int i16, int i17) {
        this.f7864b.fling(0, 0, i16, i17, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        int[] iArr = {this.f7864b.getFinalX(), this.f7864b.getFinalY()};
        int childCount = layoutManager.getChildCount();
        float f16 = 1.0f;
        if (childCount != 0) {
            View view = null;
            int i18 = Integer.MIN_VALUE;
            int i19 = Integer.MAX_VALUE;
            View view2 = null;
            for (int i26 = 0; i26 < childCount; i26++) {
                View childAt = layoutManager.getChildAt(i26);
                int position = layoutManager.getPosition(childAt);
                if (position != -1) {
                    if (position < i19) {
                        view = childAt;
                        i19 = position;
                    }
                    if (position > i18) {
                        view2 = childAt;
                        i18 = position;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(t1Var.b(view), t1Var.b(view2)) - Math.min(t1Var.e(view), t1Var.e(view2));
                if (iMax != 0) {
                    f16 = (iMax * 1.0f) / ((i18 - i19) + 1);
                }
            }
        }
        if (f16 <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArr[0]) > Math.abs(iArr[1]) ? iArr[0] : iArr[1]) / f16);
    }

    public final View k(RecyclerView.LayoutManager layoutManager, t1 t1Var) {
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

    public final t1 l(RecyclerView.LayoutManager layoutManager) {
        t1 t1Var = this.f7832e;
        if (t1Var == null || t1Var.f7911a != layoutManager) {
            this.f7832e = new r1(layoutManager);
        }
        return this.f7832e;
    }

    public final t1 m(RecyclerView.LayoutManager layoutManager) {
        t1 t1Var = this.f7831d;
        if (t1Var == null || t1Var.f7911a != layoutManager) {
            this.f7831d = new s1(layoutManager);
        }
        return this.f7831d;
    }
}
