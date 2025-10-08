package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class zg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTimeLineUI f104964d;

    public zg(FinderProfileTimeLineUI finderProfileTimeLineUI) {
        this.f104964d = finderProfileTimeLineUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderProfileTimeLineUI$fixActionBarStatus$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zT0 = com.tencent.mm.ui.oj.t0();
        FinderProfileTimeLineUI finderProfileTimeLineUI = this.f104964d;
        if (zT0) {
            com.tencent.mm.ui.ui.g(finderProfileTimeLineUI, true, true, new xg(finderProfileTimeLineUI));
        } else {
            com.tencent.mm.ui.vd.f(finderProfileTimeLineUI.getTaskId(), new yg(finderProfileTimeLineUI));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderProfileTimeLineUI$fixActionBarStatus$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
