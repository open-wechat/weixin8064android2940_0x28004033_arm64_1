package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterWeUIDemoUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterWeUIDemoUI f231338d;

    public d2(RepairerFlutterWeUIDemoUI repairerFlutterWeUIDemoUI) {
        this.f231338d = repairerFlutterWeUIDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterWeUIDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerFlutterWeUIDemoUI repairerFlutterWeUIDemoUI = this.f231338d;
        kotlinx.coroutines.l.d(repairerFlutterWeUIDemoUI.e, null, null, new c2(repairerFlutterWeUIDemoUI, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterWeUIDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
