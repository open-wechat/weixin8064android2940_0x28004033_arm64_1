package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j60 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l60 f107052d;

    public j60(l60 l60Var) {
        this.f107052d = l60Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveRehearsalBubblePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l60 l60Var = this.f107052d;
        l60Var.K0(8);
        aj0.c.e(l60Var.f107284p, aj0.b.S4, null, 2, null);
        l60.f107283r.add(Long.valueOf(((zd2.x0) l60Var.S0().a(zd2.x0.class)).f444317q.getLong(0)));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRehearsalBubblePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
