package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import wq4.g81;

/* loaded from: classes2.dex */
public final class dj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileTingAudioWithCollectionUIC f116708d;

    /* renamed from: e */
    public final /* synthetic */ g81 f116709e;

    public dj(FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC, g81 g81Var) {
        this.f116708d = finderProfileTingAudioWithCollectionUIC;
        this.f116709e = g81Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC$initTingPostLayout$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kl.D3(this.f116708d, this.f116709e, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC$initTingPostLayout$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
