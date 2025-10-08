package rc2;

import android.view.View;
import java.util.ArrayList;
import wq4.jx1;
import wq4.sd5;
import wq4.w12;
import y62.gr;

/* loaded from: classes.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f344293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w12 f344294e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jx1 f344295f;

    public s1(y1 y1Var, w12 w12Var, jx1 jx1Var) {
        this.f344293d = y1Var;
        this.f344294e = w12Var;
        this.f344295f = jx1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLivePromoteFixedEntranceWidget$setAd$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w62.c cVar = w62.c.f389175a;
        y1 y1Var = this.f344293d;
        tb2.e eVarL = y1Var.l();
        w12 w12Var = this.f344294e;
        w62.c.c(cVar, eVarL, 5, 4, ah0.v.t(w12Var.getLong(0)), 0, null, 0, 2, null, 0, j61.w0.CTRL_INDEX, null);
        gr grVar = (gr) y1Var.f344335e.T0(gr.class);
        jx1 jx1Var = this.f344295f;
        if (grVar != null) {
            sd5 sd5Var = new sd5();
            sd5Var.set(0, Long.valueOf(jx1Var.getLong(0)));
            sd5Var.set(2, 1);
            sd5Var.set(1, 4);
            sd5Var.set(3, jx1Var.getByteString(5));
            grVar.O3(sd5Var);
        }
        if (jx1Var.getBoolean(3)) {
            y1Var.n(jx1Var, Long.valueOf(w12Var.getLong(0)), new q1(jx1Var, y1Var));
        } else {
            y1.k(y1Var, new r1(y1Var, w12Var, jx1Var));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLivePromoteFixedEntranceWidget$setAd$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
