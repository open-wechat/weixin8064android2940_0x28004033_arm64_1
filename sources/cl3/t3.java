package cl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerPayDebugUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPayDebugUI f24965d;

    public t3(RepairerPayDebugUI repairerPayDebugUI) {
        this.f24965d = repairerPayDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerPayDebugUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oq4.l.h(this.f24965d.getContext(), "repairer", ".ui.RepairerPayDebugUI");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerPayDebugUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
