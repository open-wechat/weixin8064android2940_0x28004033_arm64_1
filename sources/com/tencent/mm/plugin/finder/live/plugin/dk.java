package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import java.util.ArrayList;
import wq4.e14;

/* loaded from: classes3.dex */
public final class dk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f106391d;

    public dk(rk rkVar) {
        this.f106391d = rkVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin$refreshSendGiftTargetTitleLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x52.nl nlVar = x52.nl.f420402a;
        if (((Boolean) x52.nl.f420528p5.p()).booleanValue()) {
            LiveMutableData liveMutableData = ((zd2.k2) this.f106391d.P0(zd2.k2.class)).f443873p;
            e14 e14Var = new e14();
            e14Var.set(0, "findercoin_5_14109477660941945125");
            e14Var.set(1, Boolean.TRUE);
            liveMutableData.postValue(e14Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin$refreshSendGiftTargetTitleLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
