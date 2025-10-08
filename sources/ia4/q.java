package ia4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f268996d;

    public q(l0 l0Var) {
        this.f268996d = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l0.x(this.f268996d);
        ie0.a.h(this, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
