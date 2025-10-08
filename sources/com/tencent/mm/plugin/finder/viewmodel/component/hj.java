package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class hj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f126570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f126571e;

    public hj(fl flVar, Intent intent) {
        this.f126570d = flVar;
        this.f126571e = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$checkShowRedDotBubble$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        gj gjVar = gj.f126467d;
        fl flVar = this.f126570d;
        z8VarKe.o("AuthorProfileMemberNotify", gjVar, false, np2.c.e(flVar.getActivity()));
        fl.a4(this.f126570d, false, null, false, 2, null);
        fz.e(jz.f126821y1, flVar.getActivity(), this.f126571e, 0L, null, 0, 0, false, 0, 252, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).sd(flVar.getActivity(), this.f126571e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$checkShowRedDotBubble$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
