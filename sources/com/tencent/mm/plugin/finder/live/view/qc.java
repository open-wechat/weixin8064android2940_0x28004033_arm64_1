package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class qc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yc f110241d;

    public qc(yc ycVar) {
        this.f110241d = ycVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindAttendButton$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yc ycVar = this.f110241d;
        ycVar.f110426b.W3(4);
        ycVar.b("attendClick");
        if (((zd2.d) ycVar.f110426b.business(zd2.d.class)).A3()) {
            ycVar.f110426b.O3();
        } else {
            qb2.rc rcVar = qb2.rc.f334874a;
            kc kcVar = ycVar.f110426b.f208501e;
            kotlin.jvm.internal.o.e(kcVar, "null cannot be cast to non-null type com.tencent.mm.live.plugin.ILiveStatus");
            rcVar.a((aj0.c) kcVar, ((zd2.x0) ycVar.f110426b.business(zd2.x0.class)).f444317q.getLong(0), qb2.qc.f334835i, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindAttendButton$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
