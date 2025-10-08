package y62;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import wq4.go1;
import wq4.hu1;

/* loaded from: classes3.dex */
public final class en implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ qn f430545d;

    public en(qn qnVar) {
        this.f430545d = qnVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePostModeController$initAllItemView$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lf0.g gVar = new lf0.g();
        gVar.o("type", 9);
        gVar.h("game_id", null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        pp2.qa.wf(qaVar, 47L, gVar.toString(), null, 4, null);
        qn qnVar = this.f430545d;
        go1 go1Var = (go1) ((kotlinx.coroutines.flow.g3) ((zd2.l1) qnVar.business(zd2.l1.class)).f443908m).getValue();
        if (go1Var != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            if (k4Var.Z1(qnVar.B3())) {
                if (k4Var.T1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) qnVar.business(zd2.z0.class)).f444362f).getValue()) || ((zd2.z0) qnVar.business(zd2.z0.class)).f444379z == null) {
                    qnVar.f431555s = new dn(qnVar, go1Var);
                    hu1 hu1Var = new hu1();
                    hu1Var.set(0, 1);
                    hu1Var.set(1, 1);
                    ((kotlinx.coroutines.flow.g3) ((zd2.z0) qnVar.business(zd2.z0.class)).f444362f).i(hu1Var);
                    zd2.l1 l1Var = (zd2.l1) qb2.nc.f334681a.i(zd2.l1.class);
                    if (l1Var != null) {
                        l1Var.E3(hu1Var);
                    }
                } else {
                    qn.N3(qnVar);
                }
            } else if (k4Var.T1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) qnVar.business(zd2.z0.class)).f444362f).getValue()) || ((zd2.z0) qnVar.business(zd2.z0.class)).f444379z == null) {
                com.tencent.mm.plugin.finder.live.widget.ep epVar = qnVar.f431557u;
                if (epVar != null) {
                    epVar.Q(go1Var);
                }
            } else {
                qn.N3(qnVar);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LivePostModeController$initAllItemView$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
