package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDemoSelectContactUI;
import com.tencent.mm.ui.tc;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerDemoSelectContactUI f231489d;

    public u0(RepairerDemoSelectContactUI repairerDemoSelectContactUI) {
        this.f231489d = repairerDemoSelectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d90.e1 e1Var = (d90.e1) bv4.n0.c(d90.e1.class);
        RepairerDemoSelectContactUI repairerDemoSelectContactUI = this.f231489d;
        ph5.p0 p0Var = ph5.p0.f327427d;
        ((tc) this.f231489d.startActivityForResult(((c90.r0) e1Var).aa(repairerDemoSelectContactUI, "\u9009\u62e9\u7fa4\u6210\u5458", "", p0Var, p0Var))).f196675a = t0.f231481a;
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
