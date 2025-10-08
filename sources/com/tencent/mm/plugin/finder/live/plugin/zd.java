package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class zd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f109267d;

    public zd(vf vfVar) {
        this.f109267d = vfVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vf vfVar = this.f109267d;
        ((zd2.v0) vfVar.P0(zd2.v0.class)).D1 = true;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((zd2.v0) vfVar.P0(zd2.v0.class)).D1);
        vfVar.M0(aj0.b.S2, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
