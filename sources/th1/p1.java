package th1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t1 f364523d;

    public p1(t1 t1Var) {
        this.f364523d = t1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/uic/RoamSelectAllContactUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t1 t1Var = this.f364523d;
        ft4.f fVarD3 = t1Var.f364537d;
        if (fVarD3 == null) {
            fVarD3 = t1Var.D3();
            t1Var.f364537d = fVarD3;
        }
        if (fVarD3 == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamSelectAllContactUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        b2 b2Var = (b2) fVarD3.getState();
        if (!b2Var.f364425i) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamSelectAllContactUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (b2Var.f364427n.size() == b2Var.f364426m.size()) {
            fVarD3.v(new f2(false, null, 2, null));
        } else {
            fVarD3.v(new f2(true, null, 2, null));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamSelectAllContactUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
