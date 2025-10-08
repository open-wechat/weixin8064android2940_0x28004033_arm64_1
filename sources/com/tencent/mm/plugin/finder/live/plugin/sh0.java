package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class sh0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ uh0 f108279d;

    public sh0(uh0 uh0Var) {
        this.f108279d = uh0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorRoleGuidePlugin$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f108279d.s1(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorRoleGuidePlugin$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
