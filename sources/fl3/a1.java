package fl3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDemoSelectContactUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerDemoSelectContactUI f231312d;

    public a1(RepairerDemoSelectContactUI repairerDemoSelectContactUI) {
        this.f231312d = repairerDemoSelectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c90.r0 r0Var = (c90.r0) ((d90.e1) bv4.n0.c(d90.e1.class));
        RepairerDemoSelectContactUI repairerDemoSelectContactUI = this.f231312d;
        Intent intentGa = r0Var.ga(repairerDemoSelectContactUI, "\u5ba2\u670d\u6d88\u606f", false, null);
        intentGa.putExtra("list_attr", 64);
        intentGa.putExtra("max_limit_num", 9);
        repairerDemoSelectContactUI.startActivityForResult(intentGa, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
