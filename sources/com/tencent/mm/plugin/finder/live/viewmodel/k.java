package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import android.view.View;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.na;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f110717d;

    public k(l lVar) {
        this.f110717d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveCreateAccountUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 19) {
            com.tencent.mm.plugin.finder.assist.x2.f97169a.b(4);
        }
        Intent intent = new Intent();
        intent.putExtra("key_create_scene", 4);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
        intent.putExtra("key_router_to_profile", false);
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).ob(this.f110717d.getActivity(), intent);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20694, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveCreateAccountUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
