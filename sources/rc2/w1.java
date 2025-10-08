package rc2;

import android.view.View;
import java.util.ArrayList;
import wq4.jx1;
import wq4.sd5;
import y62.gr;

/* loaded from: classes.dex */
public final class w1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.b0 f344324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f344325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jx1 f344326f;

    public w1(qd2.b0 b0Var, y1 y1Var, jx1 jx1Var) {
        this.f344324d = b0Var;
        this.f344325e = y1Var;
        this.f344326f = jx1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLivePromoteFixedEntranceWidget$setAppDownloadOrOther$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qd2.b0 b0Var = this.f344324d;
        Integer numG = b0Var.g();
        y1 y1Var = this.f344325e;
        if (numG != null) {
            int iIntValue = numG.intValue();
            w62.c cVar = w62.c.f389175a;
            tb2.e eVarL = y1Var.l();
            String jump_id = b0Var.f335569v.getJump_id();
            if (jump_id == null) {
                jump_id = "";
            }
            w62.c.c(cVar, eVarL, 5, iIntValue, jump_id, 0, null, 0, 2, null, 0, j61.w0.CTRL_INDEX, null);
        }
        gr grVar = (gr) y1Var.f344335e.T0(gr.class);
        jx1 jx1Var = this.f344326f;
        if (grVar != null) {
            sd5 sd5Var = new sd5();
            sd5Var.set(0, Long.valueOf(jx1Var.getLong(0)));
            sd5Var.set(2, 1);
            sd5Var.set(1, 4);
            sd5Var.set(3, jx1Var.getByteString(5));
            grVar.O3(sd5Var);
        }
        if (jx1Var.getBoolean(3)) {
            y1Var.n(jx1Var, null, new u1(jx1Var, y1Var, b0Var));
        } else {
            y1.k(y1Var, new v1(y1Var, b0Var));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLivePromoteFixedEntranceWidget$setAppDownloadOrOther$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
