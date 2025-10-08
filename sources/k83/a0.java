package k83;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f287262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f287263e;

    public a0(a1 a1Var, int i16) {
        this.f287262d = a1Var;
        this.f287263e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic$handleBadNetworkLogic$initNetView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a1 a1Var = this.f287262d;
        if (a1Var.f287284z) {
            a1Var.f287265d.N6(this.f287263e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic$handleBadNetworkLogic$initNetView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
