package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmDBDemoUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmDBDemoUI f231358d;

    public f3(RepairerMvvmDBDemoUI repairerMvvmDBDemoUI) {
        this.f231358d = repairerMvvmDBDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerMvvmDBDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ah0.v.N(this.f231358d.e, e3.f231347d);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerMvvmDBDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
