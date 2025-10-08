package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterHybridNavigatorDemoUI;
import com.tencent.pigeon.mm_foundation.DartServiceCallerApi;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterHybridNavigatorDemoUI f231412d;

    public l1(RepairerFlutterHybridNavigatorDemoUI repairerFlutterHybridNavigatorDemoUI) {
        this.f231412d = repairerFlutterHybridNavigatorDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterHybridNavigatorDemoUI$onCreate$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        DartServiceCallerApi dartServiceCallerApi = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).f388h;
        if (dartServiceCallerApi != null) {
            dartServiceCallerApi.flutterDemoGetMsgId("test input", new k1(this.f231412d));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterHybridNavigatorDemoUI$onCreate$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
