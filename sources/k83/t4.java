package k83;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class t4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a5 f287622d;

    public t4(a5 a5Var) {
        this.f287622d = a5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a5 a5Var = this.f287622d;
        if (a5Var.A.isEnabled()) {
            com.tencent.mm.plugin.multitalk.model.u0.f141337c++;
            com.tencent.mm.plugin.multitalk.model.e3.sa().R(a5Var.A.a());
            a5Var.y();
            if (a5Var.A.a()) {
                a5Var.A.setChecked(true);
                com.tencent.mm.plugin.multitalk.model.u0.a(3);
                com.tencent.mm.plugin.multitalk.model.e3.fa().c(true);
            } else {
                a5Var.A.setChecked(false);
                com.tencent.mm.plugin.multitalk.model.u0.a(4);
                com.tencent.mm.plugin.multitalk.model.e3.fa().c(false);
            }
            if (com.tencent.mm.plugin.multitalk.model.e3.sa().m().j()) {
                r83.g.f343355a.b(6, 2);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
