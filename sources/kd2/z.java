package kd2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f288504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f288505e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f288506f;

    public z(g0 g0Var, v1 v1Var, us4.n nVar) {
        this.f288504d = g0Var;
        this.f288505e = v1Var;
        this.f288506f = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ui/livepost/FinderLivePostHelper$showEligibilityDialog$2$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j(this.f288504d.f288471d, "eligibilityJumpInfo click cancel", null);
        this.f288505e.o();
        this.f288506f.a(oh5.f0.f319900a);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ui/livepost/FinderLivePostHelper$showEligibilityDialog$2$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
