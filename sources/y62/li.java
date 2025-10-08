package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class li implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti f431188d;

    public li(ti tiVar) {
        this.f431188d = tiVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomTextController$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ti tiVar = this.f431188d;
        String strP3 = tiVar.P3();
        if (strP3.length() == 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomTextController$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            ld2.u.f(k0Var, null, null, new ki(tiVar, strP3, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomTextController$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
