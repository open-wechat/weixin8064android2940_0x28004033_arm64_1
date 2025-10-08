package fl3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDBDemoUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerDBDemoUI f231411d;

    public l0(RepairerDBDemoUI repairerDBDemoUI) {
        this.f231411d = repairerDBDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerDBDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerDBDemoUI repairerDBDemoUI = this.f231411d;
        Intent className = new Intent().setClassName((Context) this.f231411d, "com.tencent.mm.plugin.repairer.ui.demo.RepairerDBSelectDemoUI");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(className);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerDBDemoUI, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/demo/RepairerDBDemoUI$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        repairerDBDemoUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(repairerDBDemoUI, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDBDemoUI$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDBDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
