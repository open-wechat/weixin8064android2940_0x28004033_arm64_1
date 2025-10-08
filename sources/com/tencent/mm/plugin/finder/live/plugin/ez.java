package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ez implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz f106578d;

    public ez(oz ozVar) {
        this.f106578d = ozVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveNewVisitorPostPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        aj0.c.e(this.f106578d.f107760p, aj0.b.P4, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveNewVisitorPostPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
