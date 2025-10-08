package aa4;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c3;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.r2;
import androidx.recyclerview.widget.t2;

/* loaded from: classes13.dex */
public abstract class e0 extends r2 {

    /* renamed from: a, reason: collision with root package name */
    public RecyclerView f2087a;

    /* renamed from: b, reason: collision with root package name */
    public final t2 f2088b = new d0(this);

    @Override // androidx.recyclerview.widget.r2
    public boolean a(int i16, int i17) {
        l1 l1VarD;
        int iF;
        boolean z16;
        RecyclerView.LayoutManager layoutManager = this.f2087a.getLayoutManager();
        if (layoutManager == null || this.f2087a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f2087a.getMinFlingVelocity();
        if (Math.abs(i17) <= minFlingVelocity && Math.abs(i16) <= minFlingVelocity) {
            return false;
        }
        if (!(layoutManager instanceof c3) || (l1VarD = d(layoutManager)) == null || (iF = f(layoutManager, i16, i17)) == -1) {
            z16 = false;
        } else {
            l1VarD.f7684a = iF;
            layoutManager.startSmoothScroll(l1VarD);
            z16 = true;
        }
        return z16;
    }

    public void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f2087a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        t2 t2Var = this.f2088b;
        if (recyclerView2 != null) {
            recyclerView2.U0(t2Var);
            this.f2087a.setOnFlingListener(null);
        }
        this.f2087a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.f2087a.f(t2Var);
            this.f2087a.setOnFlingListener(this);
            new Scroller(this.f2087a.getContext(), new DecelerateInterpolator());
            g();
        }
    }

    public abstract int[] c(RecyclerView.LayoutManager layoutManager, View view);

    public abstract l1 d(RecyclerView.LayoutManager layoutManager);

    public abstract View e(RecyclerView.LayoutManager layoutManager);

    public abstract int f(RecyclerView.LayoutManager layoutManager, int i16, int i17);

    public void g() {
        RecyclerView.LayoutManager layoutManager;
        View viewE;
        RecyclerView recyclerView = this.f2087a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewE = e(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewE);
        int i16 = iArrC[0];
        if (i16 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f2087a.smoothScrollBy(i16, iArrC[1]);
    }
}
