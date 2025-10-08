package ia4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f268940d;

    public d0(l0 l0Var) {
        this.f268940d = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        l0 l0Var = this.f268940d;
        l0Var.f268968g = jCurrentTimeMillis;
        e eVar = l0Var.f268966J;
        if (eVar != null) {
            eVar.f268944i = l0Var.f268983x;
        }
        if (eVar != null) {
            eVar.w();
        }
        e eVar2 = l0Var.f268966J;
        if (eVar2 != null) {
            eVar2.show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
