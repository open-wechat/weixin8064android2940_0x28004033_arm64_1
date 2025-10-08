package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLocationView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class wp implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ dq f113555d;

    public wp(dq dqVar) {
        this.f113555d = dqVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePostLocationWidget$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveLocationView finderLiveLocationView = (FinderLiveLocationView) this.f113555d.F3(R.id.l0q);
        if (finderLiveLocationView != null) {
            finderLiveLocationView.g();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostLocationWidget$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
