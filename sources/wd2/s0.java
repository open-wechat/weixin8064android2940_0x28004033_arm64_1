package wd2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.o50;
import java.util.ArrayList;
import wq4.hl4;
import wq4.rv1;
import wq4.xu4;

/* loaded from: classes.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f391071d;

    public s0(x3 x3Var) {
        this.f391071d = x3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x3 x3Var = this.f391071d;
        o50 o50Var = (o50) ((oh5.n) x3Var.f391168r1).getValue();
        rv1 rv1Var = new rv1();
        hl4 hl4Var = x3Var.f391166q1;
        rv1Var.set(18, Integer.valueOf(hl4Var != null ? hl4Var.f400889d : 0));
        rv1Var.set(14, Integer.valueOf(x3Var.V1));
        if (x3Var.Z1) {
            xu4 xu4Var = new xu4();
            xu4Var.set(0, Boolean.TRUE);
            rv1Var.set(10, xu4Var);
        }
        o50Var.Q(rv1Var, 2, new r0(x3Var));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
