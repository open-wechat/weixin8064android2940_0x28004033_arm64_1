package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import wq4.g81;

/* loaded from: classes2.dex */
public final class oi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileTingAudioUIC f117207d;

    /* renamed from: e */
    public final /* synthetic */ g81 f117208e;

    public oi(FinderProfileTingAudioUIC finderProfileTingAudioUIC, g81 g81Var) {
        this.f117207d = finderProfileTingAudioUIC;
        this.f117208e = g81Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC$initAudioPostLayout$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kl.D3(this.f117207d, this.f117208e, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC$initAudioPostLayout$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
