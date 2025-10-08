package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import wq4.e14;
import wq4.wc1;

/* loaded from: classes3.dex */
public final class gn implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f106782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wc1 f106783e;

    public gn(kn knVar, wc1 wc1Var) {
        this.f106782d = knVar;
        this.f106783e = wc1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$updateBulletShowingInfo$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!md2.k4.f304092a.A1()) {
            e14 e14Var = new e14();
            String string = this.f106783e.getString(0);
            if (string == null) {
                string = "";
            }
            e14Var.set(0, string);
            e14Var.set(1, Boolean.TRUE);
            ((zd2.k2) this.f106782d.P0(zd2.k2.class)).f443873p.postValue(e14Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$updateBulletShowingInfo$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
