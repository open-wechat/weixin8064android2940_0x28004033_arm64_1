package te2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class k1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f363968d;

    public k1(o2 o2Var) {
        this.f363968d = o2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o2 o2Var = this.f363968d;
        o2.e(o2Var, o2Var.f364004o);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
