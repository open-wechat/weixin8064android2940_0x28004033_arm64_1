package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class wg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f108867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yg f108868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wq4.h40 f108869f;

    public wg(String str, yg ygVar, wq4.h40 h40Var) {
        this.f108867d = str;
        this.f108868e = ygVar;
        this.f108869f = h40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveConcertTicketPlugin$tryToShowTicket$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Zd(2, this.f108867d);
        yg ygVar = this.f108868e;
        ((zd2.w0) ygVar.P0(zd2.w0.class)).f444290f = this.f108869f;
        if (ygVar.v0()) {
            i.q1(this.f108868e, "PORTRAIT_ACTION_GOTO_TICKET", null, 0, 6, null);
        } else {
            yg.s1(ygVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveConcertTicketPlugin$tryToShowTicket$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
