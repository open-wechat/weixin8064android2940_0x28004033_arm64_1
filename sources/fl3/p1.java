package fl3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final p1 f231453d = new p1();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterHybridNavigatorDemoUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rq2.o oVar = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).f386f;
        if (oVar != null) {
            oVar.a(0L, rq2.g0.f348572f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterHybridNavigatorDemoUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
