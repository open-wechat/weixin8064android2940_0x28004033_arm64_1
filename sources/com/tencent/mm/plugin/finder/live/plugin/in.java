package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class in implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f107020d;

    public in(kn knVar) {
        this.f107020d = knVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$updateGiftWallView$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((zd2.v6) this.f107020d.P0(zd2.v6.class)).f444274g.postValue(new zd2.s6(true, null, 2, null));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$updateGiftWallView$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
