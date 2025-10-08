package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class wk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yk f113531d;

    public wk(yk ykVar) {
        this.f113531d = ykVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        y62.nk nkVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveLikeRecommendGuidePanel$openPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yk ykVar = this.f113531d;
        com.tencent.mm.sdk.platformtools.m2.j(ykVar.H, "okBtn click", null);
        ykVar.P = false;
        ykVar.Q(9);
        qb2.nc ncVar = qb2.nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = qb2.nc.F;
        if (liveRoomControllerStore != null && (nkVar = (y62.nk) liveRoomControllerStore.controller(y62.nk.class)) != null) {
            nkVar.g4(121, 60, 1);
        }
        d0.h(ykVar, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLikeRecommendGuidePanel$openPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
