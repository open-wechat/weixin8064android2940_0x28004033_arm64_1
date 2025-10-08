package rg2;

import android.os.SystemClock;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;

/* loaded from: classes9.dex */
public final class z0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f345859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f345860e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z1 f345861f;

    public z0(long j16, int i16, z1 z1Var) {
        this.f345859d = j16;
        this.f345860e = i16;
        this.f345861f = z1Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        StringBuilder sb6 = new StringBuilder("recyclerView onPreDraw rendering completed cost: ");
        sb6.append(System.currentTimeMillis() - this.f345859d);
        sb6.append(" pullType: ");
        int i16 = this.f345860e;
        sb6.append(i16);
        sb6.append(" currentLoadingTime: ");
        z1 z1Var = this.f345861f;
        sb6.append(z1Var.L);
        sb6.append(" startAutoLoadingTime: ");
        sb6.append(z1Var.H);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", sb6.toString(), null);
        qh2.d.f337028a.h(i16, 10000);
        if (i16 == 0 || i16 == 21 || i16 == 26) {
            if (z1Var.L == 0) {
                z1Var.L = System.currentTimeMillis() - z1Var.H;
            }
            if (z1Var.f345862J == 0 && i16 == 0) {
                z1Var.f345862J = SystemClock.elapsedRealtime() - z1Var.I;
            }
        }
        z1.b(z1Var);
        FinderParentRecyclerView finderParentRecyclerView = z1Var.f345881j;
        if (finderParentRecyclerView != null) {
            finderParentRecyclerView.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }
}
