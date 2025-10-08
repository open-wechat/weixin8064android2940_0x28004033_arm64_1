package k83;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class s4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a5 f287613d;

    public s4(a5 a5Var) {
        this.f287613d = a5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.multitalk.model.u0.f141336b++;
        com.tencent.mm.plugin.multitalk.model.v0 v0VarSa = com.tencent.mm.plugin.multitalk.model.e3.sa();
        a5 a5Var = this.f287613d;
        v0VarSa.Q(!a5Var.f287308z.a());
        if (a5Var.f287308z.a()) {
            a5Var.f287308z.setChecked(false);
            com.tencent.mm.plugin.multitalk.model.u0.a(1);
            com.tencent.mm.plugin.multitalk.model.e3.fa().b(true);
            com.tencent.mm.plugin.multitalk.model.e3.Ca().getClass();
        } else {
            a5Var.f287308z.setChecked(true);
            com.tencent.mm.plugin.multitalk.model.e3.Ca().getClass();
            com.tencent.mm.plugin.multitalk.model.u0.a(2);
            com.tencent.mm.plugin.multitalk.model.e3.fa().b(false);
        }
        if (com.tencent.mm.plugin.multitalk.model.e3.sa().m().j()) {
            r83.g.f343355a.b(5, 2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
