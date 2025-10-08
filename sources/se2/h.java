package se2;

import android.view.View;
import java.util.ArrayList;
import qe2.z2;
import wq4.or1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f355025d;

    public h(n nVar) {
        this.f355025d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tr1 tr1Var;
        tr1 tr1Var2;
        or1 or1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin$initRunningView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f355025d;
        int integer = 0;
        long j16 = ((zd2.x0) nVar.P0(zd2.x0.class)).f444317q.getLong(0);
        long j17 = ((z2) nVar.P0(z2.class)).f336344r.f406885d;
        long j18 = ((zd2.x0) nVar.P0(zd2.x0.class)).f444313m;
        String str = ((zd2.x0) nVar.P0(zd2.x0.class)).f444321u;
        xd2.x xVar = ((z2) nVar.P0(z2.class)).f336339m;
        int integer2 = (xVar == null || (tr1Var2 = xVar.f422778d) == null || (or1Var = (or1) tr1Var2.getCustom(5)) == null) ? 0 : or1Var.getInteger(0);
        int i16 = rb2.k0.f343987v;
        xd2.x xVar2 = ((z2) nVar.P0(z2.class)).f336339m;
        if (xVar2 != null && (tr1Var = xVar2.f422778d) != null) {
            integer = tr1Var.getInteger(6);
        }
        new rb2.k0(new rb2.l0(j16, j18, str, 0, "", integer2, "", 1, integer, j17, null, null, 0, null, null)).j().K(new j(nVar));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin$initRunningView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
