package pl3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g2 f328185d;

    public e2(g2 g2Var) {
        this.f328185d = g2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerFloatBallDebugUIC$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            xVarDa.p();
        }
        co.a.makeText(this.f328185d.getContext(), "\u6e05\u9664\u6210\u529f", 0).show();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerFloatBallDebugUIC$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
