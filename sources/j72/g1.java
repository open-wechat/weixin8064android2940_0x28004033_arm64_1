package j72;

import android.view.View;
import java.util.ArrayList;
import wq4.hb4;

/* loaded from: classes3.dex */
public final class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f278203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hb4 f278204e;

    public g1(o1 o1Var, hb4 hb4Var) {
        this.f278203d = o1Var;
        this.f278204e = hb4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o1 o1Var = this.f278203d;
        ld2.u.p(o1Var.f278289b, null, null, new f1(this.f278204e, o1Var, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
