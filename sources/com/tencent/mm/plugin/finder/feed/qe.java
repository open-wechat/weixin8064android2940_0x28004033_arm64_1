package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.hs4;

/* loaded from: classes.dex */
public final class qe implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ze f102958d;

    /* renamed from: e */
    public final /* synthetic */ hs4 f102959e;

    public qe(ze zeVar, hs4 hs4Var) {
        this.f102958d = zeVar;
        this.f102959e = hs4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$setTopRightBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f102959e.getString(1));
        intent.putExtra("convertActivityFromTranslucent", true);
        oq4.l.j(this.f102958d.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$setTopRightBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
