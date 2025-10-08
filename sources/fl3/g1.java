package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterEmojiBridgeUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterEmojiBridgeUI f231367d;

    public g1(RepairerFlutterEmojiBridgeUI repairerFlutterEmojiBridgeUI) {
        this.f231367d = repairerFlutterEmojiBridgeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterEmojiBridgeUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerFlutterEmojiBridgeUI repairerFlutterEmojiBridgeUI = this.f231367d;
        kotlinx.coroutines.l.d(repairerFlutterEmojiBridgeUI.f, null, null, new f1(repairerFlutterEmojiBridgeUI, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterEmojiBridgeUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
