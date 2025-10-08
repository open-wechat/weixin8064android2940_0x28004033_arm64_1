package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class rh0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ uh0 f108109d;

    /* renamed from: e */
    public final /* synthetic */ Activity f108110e;

    public rh0(uh0 uh0Var, Activity activity) {
        this.f108109d = uh0Var;
        this.f108110e = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorRoleGuidePlugin$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qb2.dd ddVarV0 = this.f108109d.V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).q(this.f108110e, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorRoleGuidePlugin$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
