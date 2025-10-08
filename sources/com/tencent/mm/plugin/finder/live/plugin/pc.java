package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class pc implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wc f107824d;

    public pc(wc wcVar) {
        this.f107824d = wcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveChargePayLazyPlugin$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveChargePayLazyPlugin$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        wc wcVar = this.f107824d;
        if (wcVar.C == 3) {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_CHARGE_VISITOR_LICENSE_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) objM).booleanValue()) {
                wc.t1(wcVar);
            } else {
                Context context = wcVar.f3734d.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ek2.d dVar = new ek2.d(context, false, ((zd2.v0) wcVar.P0(zd2.v0.class)).V1 == 2, ((zd2.x0) wcVar.P0(zd2.x0.class)).f444313m);
                String string = dVar.getContext().getResources().getString(R.string.d9i);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String string2 = dVar.getContext().getResources().getString(R.string.d9g);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                dVar.b(true, string, string2, new oc(wcVar));
            }
        } else {
            wcVar.z1(true, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveChargePayLazyPlugin$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
