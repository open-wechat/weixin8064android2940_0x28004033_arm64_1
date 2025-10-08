package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDemoSelectContactUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerDemoSelectContactUI f231536d;

    public z0(RepairerDemoSelectContactUI repairerDemoSelectContactUI) {
        this.f231536d = repairerDemoSelectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c90.r0 r0Var = (c90.r0) ((d90.e1) bv4.n0.c(d90.e1.class));
        RepairerDemoSelectContactUI repairerDemoSelectContactUI = this.f231536d;
        repairerDemoSelectContactUI.startActivityForResult(r0Var.fa(repairerDemoSelectContactUI, "\u6298\u53e0\u7684\u804a\u5929", false, null), 1);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
