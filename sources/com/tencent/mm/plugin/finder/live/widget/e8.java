package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f8 f111660d;

    public e8(f8 f8Var) {
        this.f111660d = f8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveBecomeSuperFansDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f111660d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveBecomeSuperFansDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
