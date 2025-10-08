package pl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.uic.RepairerUicStateDemo;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class w3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerUicStateDemo f328329d;

    public w3(RepairerUicStateDemo repairerUicStateDemo) {
        this.f328329d = repairerUicStateDemo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerUicStateDemo$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlinx.coroutines.y0.d(this.f328329d.getLifecycleAsyncScope(), "cancel by click!", null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerUicStateDemo$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
