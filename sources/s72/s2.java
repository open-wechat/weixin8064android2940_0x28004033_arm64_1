package s72;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n3 f353308d;

    public s2(n3 n3Var) {
        this.f353308d = n3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingPromoteController$onFocusFeedCenter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n3 n3Var = this.f353308d;
        BaseFinderFeed baseFinderFeed = n3Var.f369882d.f369889h;
        sf2.f1 f1Var = baseFinderFeed instanceof sf2.f1 ? (sf2.f1) baseFinderFeed : null;
        if (f1Var == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingPromoteController$onFocusFeedCenter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        v42.e eVar = (v42.e) n3Var.B3(v42.e.class);
        if (eVar != null) {
            c75.s0 s0Var = n3Var.f369882d.f369890i;
            kotlin.jvm.internal.o.d(s0Var);
            kotlin.jvm.internal.o.d(view);
            ((v32.l) eVar).T3("7", s0Var, f1Var, view, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingPromoteController$onFocusFeedCenter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
