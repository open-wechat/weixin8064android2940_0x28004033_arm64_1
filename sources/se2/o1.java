package se2;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import qe2.z2;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class o1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f355084d;

    public o1(u1 u1Var) {
        this.f355084d = u1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        tr1 tr1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardWinnerListWidget$initWinnerListView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u1 u1Var = this.f355084d;
        xd2.x xVar = ((z2) u1Var.f355118a.P0(z2.class)).f336339m;
        if (xVar != null && (tr1Var = xVar.f422778d) != null) {
            i0 i0Var = u1Var.f355118a;
            i0Var.getClass();
            v0 v0Var = i0Var.H;
            if (v0Var != null) {
                v0Var.d(tr1Var, false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardWinnerListWidget$initWinnerListView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
