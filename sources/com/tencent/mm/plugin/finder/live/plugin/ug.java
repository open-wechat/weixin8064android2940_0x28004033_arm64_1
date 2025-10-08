package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ug implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yg f108545d;

    public ug(yg ygVar) {
        this.f108545d = ygVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveConcertTicketPlugin$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yg ygVar = this.f108545d;
        ((zd2.w0) ygVar.P0(zd2.w0.class)).f444291g = false;
        ygVar.K0(8);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveConcertTicketPlugin$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
