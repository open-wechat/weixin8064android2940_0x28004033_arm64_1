package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ch0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hh0 f106239d;

    public ch0(hh0 hh0Var) {
        this.f106239d = hh0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorOnlyAudioModePlugin$mount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hh0 hh0Var = this.f106239d;
        ((zd2.v0) hh0Var.P0(zd2.v0.class)).D1 = !((zd2.v0) hh0Var.P0(zd2.v0.class)).D1;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((zd2.v0) hh0Var.P0(zd2.v0.class)).D1);
        hh0Var.f106880p.statusChange(aj0.b.S2, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorOnlyAudioModePlugin$mount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
