package j72;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.hb4;

/* loaded from: classes3.dex */
public final class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f278424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f278425e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hb4 f278426f;

    public z0(o1 o1Var, w0 w0Var, hb4 hb4Var) {
        this.f278424d = o1Var;
        this.f278425e = w0Var;
        this.f278426f = hb4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o1 o1Var = this.f278424d;
        m2.j(o1Var.f278290c, "participatedBtn clicked", null);
        if (!o1.a(o1Var)) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        kotlinx.coroutines.x0 x0Var = this.f278425e.f20430d;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new y0(o1Var, this.f278426f, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1$_onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
