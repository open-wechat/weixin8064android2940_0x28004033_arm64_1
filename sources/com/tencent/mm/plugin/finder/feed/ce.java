package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ce implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ze f100607d;

    public ce(ze zeVar) {
        this.f100607d = zeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f100607d.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
