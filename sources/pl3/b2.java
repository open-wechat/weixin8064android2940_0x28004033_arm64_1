package pl3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g2 f328163d;

    public b2(g2 g2Var) {
        this.f328163d = g2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerFloatBallDebugUIC$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f328163d.f328208h.c1();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerFloatBallDebugUIC$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
