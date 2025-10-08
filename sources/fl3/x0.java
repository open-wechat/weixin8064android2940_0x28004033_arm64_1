package fl3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDemoSelectContactUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerDemoSelectContactUI f231513d;

    public x0(RepairerDemoSelectContactUI repairerDemoSelectContactUI) {
        this.f231513d = repairerDemoSelectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c90.r0 r0Var = (c90.r0) ((d90.e1) bv4.n0.c(d90.e1.class));
        r0Var.getClass();
        RepairerDemoSelectContactUI context = this.f231513d;
        kotlin.jvm.internal.o.g(context, "context");
        Intent intentSa = r0Var.sa(context, true, false, true);
        RepairerDemoSelectContactUI repairerDemoSelectContactUI = this.f231513d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intentSa);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerDemoSelectContactUI, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        repairerDemoSelectContactUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(repairerDemoSelectContactUI, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
