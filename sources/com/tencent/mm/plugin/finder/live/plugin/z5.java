package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class z5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b6 f109218d;

    public z5(b6 b6Var) {
        this.f109218d = b6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorInviteMicBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b6 b6Var = this.f109218d;
        com.tencent.mm.sdk.platformtools.m2.j(b6Var.f106060i, "close promote", null);
        ((zd2.e5) b6Var.f106056e.a(zd2.e5.class)).f443750f.postValue(null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorInviteMicBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
