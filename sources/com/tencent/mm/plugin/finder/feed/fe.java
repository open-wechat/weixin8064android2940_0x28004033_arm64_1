package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class fe implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ze f100859d;

    public fe(ze zeVar) {
        this.f100859d = zeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f100859d.I3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
