package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmMainDBDemoUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmMainDBDemoUI f231530d;

    public y3(RepairerMvvmMainDBDemoUI repairerMvvmMainDBDemoUI) {
        this.f231530d = repairerMvvmMainDBDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerMvvmMainDBDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ah0.v.N(this.f231530d.f, x3.f231516d);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerMvvmMainDBDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
