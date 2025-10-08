package vf2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m0 f381384d;

    public y(m0 m0Var) {
        this.f381384d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f381384d.getActivity().onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
