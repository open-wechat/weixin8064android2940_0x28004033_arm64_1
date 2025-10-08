package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class ym implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ OccupyFinderUI34 f104944d;

    public ym(OccupyFinderUI34 occupyFinderUI34) {
        this.f104944d = occupyFinderUI34;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        OccupyFinderUI34 occupyFinderUI34 = this.f104944d;
        occupyFinderUI34.finish();
        occupyFinderUI34.T6(-2, "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
