package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import wq4.g81;

/* loaded from: classes2.dex */
public final class ni implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g32.n6 f117177d;

    /* renamed from: e */
    public final /* synthetic */ FinderProfileTingAudioUIC f117178e;

    public ni(g32.n6 n6Var, FinderProfileTingAudioUIC finderProfileTingAudioUIC) {
        this.f117177d = n6Var;
        this.f117178e = finderProfileTingAudioUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC$initAudioPostLayout$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g81 g81VarS = this.f117177d.S();
        if (g81VarS != null) {
            kl.D3(this.f117178e, g81VarS, null, 2, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderProfileTingAudioUIC", "gotoLiteApp but postLiteApp is null", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC$initAudioPostLayout$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
