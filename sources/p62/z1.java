package p62;

import android.app.Activity;
import com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC;

/* loaded from: classes3.dex */
public final class z1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAnchorUIC f325253d;

    public z1(FinderLiveAnchorUIC finderLiveAnchorUIC) {
        this.f325253d = finderLiveAnchorUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveAnchorUIC finderLiveAnchorUIC = this.f325253d;
        if (finderLiveAnchorUIC.f105691g == null) {
            Activity context = finderLiveAnchorUIC.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            finderLiveAnchorUIC.f105691g = new com.tencent.mm.ui.tools.z3(context);
            FinderLiveAnchorUIC finderLiveAnchorUIC2 = this.f325253d;
            com.tencent.mm.ui.tools.z3 z3Var = finderLiveAnchorUIC2.f105691g;
            if (z3Var != null) {
                z3Var.f197543b = new x1(finderLiveAnchorUIC2);
            }
            com.tencent.mm.ui.tools.z3 z3Var2 = this.f325253d.f105691g;
            if (z3Var2 != null) {
                z3Var2.f197544c = y1.f325235a;
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var3 = this.f325253d.f105691g;
        if (z3Var3 != null) {
            z3Var3.e();
        }
    }
}
