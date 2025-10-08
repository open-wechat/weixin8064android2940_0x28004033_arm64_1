package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f109992d;

    public h7(di5.a aVar) {
        this.f109992d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveGoToSkinSettingView$renderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xc2.e.b(xc2.e.f422337a, "anchor_live_skin_seg", true, false, 4, null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SKIN_SEG_RED_SHOWN_BOOLEAN_SYNC, Boolean.TRUE);
        this.f109992d.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveGoToSkinSettingView$renderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
