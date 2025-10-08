package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class v3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f117398d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f117399e;

    public v3(g4 g4Var, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f117398d = g4Var;
        this.f117399e = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$onResume$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g4.P3(this.f117398d, "set", 0, null, 0, null, 30, null);
        g4 g4Var = this.f117398d;
        g4Var.f116795m = true;
        g4Var.K3().setChecked(true);
        g4Var.I3(true);
        this.f117399e.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$onResume$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
