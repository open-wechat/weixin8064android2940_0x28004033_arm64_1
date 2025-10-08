package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterWeUIDemoUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class z1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterWeUIDemoUI f231537d;

    public z1(RepairerFlutterWeUIDemoUI repairerFlutterWeUIDemoUI) {
        this.f231537d = repairerFlutterWeUIDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterWeUIDemoUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerFlutterWeUIDemoUI repairerFlutterWeUIDemoUI = this.f231537d;
        kotlinx.coroutines.l.d(repairerFlutterWeUIDemoUI.e, null, null, new y1(repairerFlutterWeUIDemoUI, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterWeUIDemoUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
