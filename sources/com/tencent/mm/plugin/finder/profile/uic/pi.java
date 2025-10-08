package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import wq4.g81;

/* loaded from: classes2.dex */
public final class pi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileTingAudioUIC f117237d;

    /* renamed from: e */
    public final /* synthetic */ g81 f117238e;

    public pi(FinderProfileTingAudioUIC finderProfileTingAudioUIC, g81 g81Var) {
        this.f117237d = finderProfileTingAudioUIC;
        this.f117238e = g81Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC$initAudioPostLayout$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kl.D3(this.f117237d, this.f117238e, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC$initAudioPostLayout$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
