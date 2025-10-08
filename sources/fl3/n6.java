package fl3;

import android.view.View;
import android.widget.Toast;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerTextStatusShowConfigUI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class n6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerTextStatusShowConfigUI f231443d;

    public n6(RepairerTextStatusShowConfigUI repairerTextStatusShowConfigUI) {
        this.f231443d = repairerTextStatusShowConfigUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerTextStatusShowConfigUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((ia0.z0) ((ja0.f0) bv4.n0.c(ja0.f0.class))).getClass();
        com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
        Iterator it = ((ph5.h) r44.a.f341968m).iterator();
        while (it.hasNext()) {
            r4VarG.C(r44.u.f342021a.c((r44.a) it.next()), false);
        }
        for (int iM = r4VarG.m(r44.u.f342021a.d()); -1 < iM; iM--) {
            r4VarG.y(r44.u.f342021a.b(iM), 0L);
        }
        r4VarG.x(r44.u.f342021a.d(), 0);
        r4VarG.x("V7_T2_P13_StateDailyReportTime_StatusAffDBTransfer_" + rg0.j1.b().h(), 0);
        Toast.makeText(this.f231443d.getContext(), "done", 0).show();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerTextStatusShowConfigUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
