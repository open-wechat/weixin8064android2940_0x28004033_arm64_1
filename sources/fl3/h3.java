package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmDBDemoUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmDBDemoUI f231377d;

    public h3(RepairerMvvmDBDemoUI repairerMvvmDBDemoUI) {
        this.f231377d = repairerMvvmDBDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerMvvmDBDemoUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ah0.v.N(this.f231377d.e, g3.f231369d);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerMvvmDBDemoUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
