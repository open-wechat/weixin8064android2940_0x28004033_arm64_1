package fl3;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmListDemoUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class r3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmListDemoUI f231470d;

    public r3(RepairerMvvmListDemoUI repairerMvvmListDemoUI) {
        this.f231470d = repairerMvvmListDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerMvvmListDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RepairerMvvmListDemoUI.m;
        RepairerMvvmListDemoUI repairerMvvmListDemoUI = this.f231470d;
        repairerMvvmListDemoUI.L6().a().setAdapter((pb3.t0) ((oh5.n) repairerMvvmListDemoUI.g).getValue());
        repairerMvvmListDemoUI.L6().a().setLayoutManager(new LinearLayoutManager(repairerMvvmListDemoUI));
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerMvvmListDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
