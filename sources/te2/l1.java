package te2;

import android.view.View;
import java.util.ArrayList;
import wq4.rv1;

/* loaded from: classes6.dex */
public final class l1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f363973d;

    public l1(o2 o2Var) {
        this.f363973d = o2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rv1 rv1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o2 o2Var = this.f363973d;
        f fVar = o2Var.f363997f;
        kotlinx.coroutines.l.d(us4.m.b(o2Var.f363996e), null, null, new m2(o2Var, (fVar == null || (rv1Var = ((x0) fVar).f364116q) == null) ? null : rv1Var.getString(4), null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
