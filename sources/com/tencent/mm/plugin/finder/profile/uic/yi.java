package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import wq4.e54;

/* loaded from: classes2.dex */
public final class yi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileTingAudioWithCollectionUIC f117528d;

    /* renamed from: e */
    public final /* synthetic */ e54 f117529e;

    public yi(FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC, e54 e54Var) {
        this.f117528d = finderProfileTingAudioWithCollectionUIC;
        this.f117529e = e54Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC$initAudioListLayout$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderProfileTingAudioWithCollectionUIC.F3(this.f117528d, this.f117529e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioWithCollectionUIC$initAudioListLayout$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
