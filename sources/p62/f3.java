package p62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j3 f324747d;

    public f3(j3 j3Var) {
        this.f324747d = j3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveCommonLuckyMoneyBubbleViewCallback$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t3 t3Var = this.f324747d.f324849f;
        if (t3Var != null) {
            ((z3) t3Var).f();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveCommonLuckyMoneyBubbleViewCallback$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
