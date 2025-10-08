package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterStatusDemoUI;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes3.dex */
public final class x1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterStatusDemoUI f231514d;

    public x1(RepairerFlutterStatusDemoUI repairerFlutterStatusDemoUI) {
        this.f231514d = repairerFlutterStatusDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterStatusDemoUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Map mapK = ph5.c1.k(new oh5.l("status_card_scene", 1));
        bv4.m mVarC = bv4.n0.c(ja0.c0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ja0.c0.gb((ja0.c0) mVarC, this.f231514d, "StatusDemo", mapK, null, null, 24, null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterStatusDemoUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
