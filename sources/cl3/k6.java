package cl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerXLogUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerXLogUI f24869d;

    public k6(RepairerXLogUI repairerXLogUI) {
        this.f24869d = repairerXLogUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerXLogUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerXLogUI repairerXLogUI = this.f24869d;
        repairerXLogUI.e = com.tencent.mm.ui.widget.dialog.r3.g(repairerXLogUI, "\u6b63\u5728\u5904\u7406...", true, 0, null);
        ((rd5.t0) rd5.t0.f344539d).g(new j6(this.f24869d));
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerXLogUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
